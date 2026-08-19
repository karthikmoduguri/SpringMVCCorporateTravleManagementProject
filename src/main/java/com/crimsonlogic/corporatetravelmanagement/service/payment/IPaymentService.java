package com.crimsonlogic.corporatetravelmanagement.service.payment;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.Payment;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.PaymentResult;
import com.crimsonlogic.corporatetravelmanagement.enums.PaymentMethod;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Optional;

public interface IPaymentService {

    PaymentResult processBookingPayment(
            String bookingId,
            PaymentMethod paymentMethod,
            String paymentInput,
            HttpSession session)
            throws InvalidDataException;

    Optional<Payment> searchPaymentById(
            String paymentId,
            HttpSession session
    );

    Optional<Payment> getPaymentByBookingId(
            String bookingId,
            HttpSession session
    );

    List<Payment> getMyPayments(
            HttpSession session
    );

    List<Payment> getPaymentsByTravelRequest(
            String travelRequestId,
            HttpSession session
    );

    List<Payment> getAllPayments(
            HttpSession session
    );
}