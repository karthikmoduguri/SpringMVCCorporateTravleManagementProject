package com.crimsonlogic.corporatetravelmanagement.service.payment;

import com.crimsonlogic.corporatetravelmanagement.enums.PaymentMethod;
import com.crimsonlogic.corporatetravelmanagement.enums.PaymentPurpose;
import com.crimsonlogic.corporatetravelmanagement.enums.PaymentStatus;

import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.payment.InvalidPaymentException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.payment.PaymentFailedException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.payment.PaymentNotFoundException;

import com.crimsonlogic.corporatetravelmanagement.mapper.BookingMapper;
import com.crimsonlogic.corporatetravelmanagement.mapper.PaymentMapper;

import com.crimsonlogic.corporatetravelmanagement.mapper.UserMapper;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.Payment;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.PaymentResult;

import com.crimsonlogic.corporatetravelmanagement.service.booking.BookingService;

import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;
import com.crimsonlogic.corporatetravelmanagement.utility.common.ValidationUtility;

import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentService implements IPaymentService {

    private final PaymentMapper paymentMapper;
    private final BookingMapper bookingMapper;
    private final BookingService bookingService;

    private final UserMapper userMapper;


    // =========================================================
    // CONSTRUCTOR INJECTION
    // =========================================================

    public PaymentService(
            PaymentMapper paymentMapper,
            BookingMapper bookingMapper,
            BookingService bookingService, UserMapper userMapper) {

        this.paymentMapper = paymentMapper;
        this.bookingMapper = bookingMapper;
        this.bookingService = bookingService;
        this.userMapper = userMapper;
    }


    // =========================================================
    // PROCESS BOOKING PAYMENT
    // =========================================================

    @Override
    public PaymentResult processBookingPayment(
            String bookingId,
            PaymentMethod paymentMethod,
            String paymentInput,
            HttpSession session)
            throws InvalidDataException {

        // -----------------------------------------------------
        // SESSION VALIDATION
        // -----------------------------------------------------

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            throw new InvalidDataException(
                    "User is not logged in."
            );
        }


        // -----------------------------------------------------
        // BOOKING ID VALIDATION
        // -----------------------------------------------------

        if (bookingId == null ||
                bookingId.isBlank()) {

            throw new InvalidPaymentException(
                    "Booking ID is required."
            );
        }

        bookingId =
                bookingId.trim().toUpperCase();


        if (!ValidationUtility.isValidId(
                bookingId)) {

            throw new InvalidPaymentException(
                    "Invalid booking ID."
            );
        }


        // -----------------------------------------------------
        // PAYMENT METHOD VALIDATION
        // -----------------------------------------------------

        if (paymentMethod == null) {

            throw new InvalidPaymentException(
                    "Payment method is required."
            );
        }


        // -----------------------------------------------------
        // PAYMENT INPUT VALIDATION
        // -----------------------------------------------------

        if (paymentInput == null ||
                paymentInput.isBlank()) {

            throw new InvalidPaymentException(
                    "Payment details are required."
            );
        }


        // -----------------------------------------------------
        // FIND BOOKING
        // -----------------------------------------------------

        Booking booking =
                bookingMapper
                        .getBookingById(
                                bookingId
                        );

        if (booking == null) {

            throw new PaymentNotFoundException(
                    "Booking not found."
            );
        }


        // -----------------------------------------------------
        // BOOKING STATUS VALIDATION
        // -----------------------------------------------------

        if (booking.getBookingStatus() == null) {

            throw new InvalidPaymentException(
                    "Booking status is invalid."
            );
        }


        if (booking.getBookingStatus()
                .name()
                .equals("CANCELLED")) {

            throw new InvalidPaymentException(
                    "Cancelled booking cannot be paid."
            );
        }


        // -----------------------------------------------------
        // ALREADY BOOKED VALIDATION
        // -----------------------------------------------------

        if (booking.getBookingStatus()
                .name()
                .equals("BOOKED")) {

            throw new InvalidPaymentException(
                    "Booking is already confirmed."
            );
        }


        // -----------------------------------------------------
        // AMOUNT VALIDATION
        // -----------------------------------------------------

        double amount =
                booking.getBookingCost();

        if (!ValidationUtility.isValidAmount(
                amount)) {

            throw new InvalidPaymentException(
                    "Invalid booking amount."
            );
        }


        // -----------------------------------------------------
        // CHECK EXISTING PAYMENT
        // -----------------------------------------------------

        List<Payment> existingPayments =
                paymentMapper
                        .getPaymentsByBookingId(
                                bookingId
                        );

        boolean alreadyPaid =
                existingPayments
                        .stream()
                        .anyMatch(payment ->
                                payment.getStatus()
                                        == PaymentStatus.SUCCESS
                        );

        if (alreadyPaid) {

            throw new InvalidPaymentException(
                    "Booking has already been paid."
            );
        }


        // -----------------------------------------------------
        // EMPLOYEE
        // -----------------------------------------------------

        String employeeId =
                loginUser.getUserId();


        // -----------------------------------------------------
        // CREATE PAYMENT
        // -----------------------------------------------------

        Payment payment =
                new Payment(
                        IdGenerator
                                .generatePaymentId(),

                        booking.getBookingId(),

                        booking.getRequestId(),

                        employeeId,

                        amount,

                        paymentMethod,

                        PaymentPurpose.BOOKING
                );


        // -----------------------------------------------------
        // PAYMENT PROCESSING
        // -----------------------------------------------------

        boolean successful =
                validatePaymentInput(
                        paymentMethod,
                        paymentInput
                );


        // -----------------------------------------------------
        // PAYMENT FAILED
        // -----------------------------------------------------

        if (!successful) {

            payment.setStatus(
                    PaymentStatus.FAILED
            );

            payment.setFailureReason(
                    "Payment validation failed."
            );

            payment.setPaymentDate(
                    LocalDateTime.now()
            );

            paymentMapper.addPayment(
                    payment
            );

            throw new PaymentFailedException(
                    "Payment failed. Please verify your payment details."
            );
        }


        // -----------------------------------------------------
        // PAYMENT SUCCESS
        // -----------------------------------------------------

        String transactionId =
                IdGenerator
                        .generateTransactionId();


        payment.setStatus(
                PaymentStatus.SUCCESS
        );

        payment.setTransactionId(
                transactionId
        );

        payment.setPaymentDate(
                LocalDateTime.now()
        );


        // -----------------------------------------------------
        // SAVE PAYMENT
        // -----------------------------------------------------

        paymentMapper.addPayment(
                payment
        );


        // -----------------------------------------------------
        // CONFIRM THIS BOOKING ONLY
        // -----------------------------------------------------

        try {

            bookingService.confirmBooking(
                    bookingId,
                    session
            );

        } catch (Exception e) {

            throw new PaymentFailedException(
                    "Payment was successful, but booking confirmation failed."
            );
        }


        // -----------------------------------------------------
        // SUCCESS RESULT
        // -----------------------------------------------------

        return new PaymentResult(
                true,
                transactionId,
                "Payment successful and booking confirmed."
        );
    }


    // =========================================================
    // PAYMENT INPUT VALIDATION
    // =========================================================

    private boolean validatePaymentInput(
            PaymentMethod paymentMethod,
            String paymentInput) {

        String value =
                paymentInput.trim();


        switch (paymentMethod.name()) {


            // -------------------------------------------------
            // CARD
            // -------------------------------------------------

            case "CARD":

                /*
                 * Demo validation:
                 *
                 * Card number must contain
                 * exactly 16 digits.
                 *
                 * Real card details are NOT stored.
                 */

                return value.matches(
                        "\\d{16}"
                );


            // -------------------------------------------------
            // UPI
            // -------------------------------------------------

            case "UPI":

                return value.matches(
                        "[a-zA-Z0-9._-]+@[a-zA-Z]{2,}"
                );


            // -------------------------------------------------
            // NET BANKING
            // -------------------------------------------------

            case "NET_BANKING":

                return value.length() >= 4;


            // -------------------------------------------------
            // UNKNOWN PAYMENT METHOD
            // -------------------------------------------------

            default:

                return false;
        }
    }


    // =========================================================
    // SEARCH PAYMENT
    // =========================================================

    @Override
    public Optional<Payment> searchPaymentById(
            String paymentId,
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return Optional.empty();
        }


        if (paymentId == null ||
                paymentId.isBlank()) {

            return Optional.empty();
        }


        Payment payment =
                paymentMapper
                        .getPaymentById(
                                paymentId
                                        .trim()
                                        .toUpperCase()
                        );


        if (payment == null) {

            return Optional.empty();
        }


        return Optional.of(payment);
    }


    // =========================================================
    // PAYMENT BY BOOKING
    // =========================================================

    @Override
    public Optional<Payment> getPaymentByBookingId(
            String bookingId,
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {
            return Optional.empty();
        }

        if (bookingId == null ||
                bookingId.isBlank()) {

            return Optional.empty();
        }

        List<Payment> payments =
                paymentMapper
                        .getPaymentsByBookingId(
                                bookingId
                                        .trim()
                                        .toUpperCase()
                        );

        return payments
                .stream()
                .findFirst();
    }


    // =========================================================
    // MY PAYMENTS
    // =========================================================

    @Override
    public List<Payment> getMyPayments(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return Collections.emptyList();
        }

        Role role = loginUser.getRole();

        // =====================================================
        // EMPLOYEE
        // =====================================================

        if (role == Role.EMPLOYEE) {

            return paymentMapper
                    .getPaymentsByEmployeeId(
                            loginUser.getUserId()
                    );
        }

        // =====================================================
        // MANAGER
        // =====================================================

        if (role == Role.MANAGER) {

            List<String> employeeIds =
                    userMapper.getEmployeesByManager(
                            loginUser.getUserId()
                    );

            if (employeeIds == null ||
                    employeeIds.isEmpty()) {

                return Collections.emptyList();
            }

            return paymentMapper
                    .getPaymentsByEmployees(
                            employeeIds
                    );
        }

        // =====================================================
        // ADMIN
        // =====================================================

        if (role == Role.ADMIN) {

            return paymentMapper
                    .getAllPayments();
        }

        return Collections.emptyList();
    }


    // =========================================================
    // PAYMENTS BY TRAVEL REQUEST
    // =========================================================

    @Override
    public List<Payment> getPaymentsByTravelRequest(
            String travelRequestId,
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return List.of();
        }


        if (travelRequestId == null ||
                travelRequestId.isBlank()) {

            return List.of();
        }


        return paymentMapper
                .getPaymentsByTravelRequestId(
                        travelRequestId
                                .trim()
                                .toUpperCase()
                );
    }


    // =========================================================
    // ALL PAYMENTS
    // =========================================================

    @Override
    public List<Payment> getAllPayments(
            HttpSession session) {

        LoginUser loginUser =
                WebSessionManager
                        .getCurrentUser(session);

        if (loginUser == null) {

            return List.of();
        }


        /*
         * Employees can see only their own payments.
         *
         * Managers/Admins can see all payments.
         */

        if (loginUser.getRole()
                .name()
                .equals("EMPLOYEE")) {

            return getMyPayments(session);
        }


        return paymentMapper
                .getAllPayments();
    }
}