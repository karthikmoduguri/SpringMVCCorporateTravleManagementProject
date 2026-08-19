package com.crimsonlogic.corporatetravelmanagement.mapper;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.Payment;

import java.util.List;

public interface PaymentMapper {

    int addPayment(Payment payment);

    Payment getPaymentById(String paymentId);

    List<Payment> getPaymentsByBookingId(
            String bookingId);

    List<Payment> getPaymentsByTravelRequestId(
            String travelRequestId);

    List<Payment> getPaymentsByEmployeeId(
            String employeeId);
    List<Payment> getPaymentsByEmployees(
            List<String> employeeIds);
    List<Payment> getAllPayments();

    int updatePayment(Payment payment);

}