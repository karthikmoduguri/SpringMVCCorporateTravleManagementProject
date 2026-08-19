package com.crimsonlogic.corporatetravelmanagement.controller.payment;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.PaymentMethod;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.payment.PaymentResult;
import com.crimsonlogic.corporatetravelmanagement.service.payment.IPaymentService;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private final IPaymentService paymentService;

    public PaymentController(
            IPaymentService paymentService) {

        this.paymentService = paymentService;
    }

    // =====================================================
    // PAYMENT FORM
    // =====================================================

    @GetMapping("/pay/{bookingId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String paymentForm(
            @PathVariable String bookingId,
            Model model) {

        model.addAttribute(
                "bookingId",
                bookingId
        );

        model.addAttribute(
                "paymentMethods",
                PaymentMethod.values()
        );

        return "payment/pay";
    }

    // =====================================================
    // PROCESS PAYMENT
    // =====================================================

    @PostMapping("/process")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String processPayment(
            @RequestParam("bookingId")
            String bookingId,

            @RequestParam("paymentMethod")
            PaymentMethod paymentMethod,

            @RequestParam("paymentInput")
            String paymentInput,

            HttpSession session,
            Model model) throws InvalidDataException {

        PaymentResult result =
                paymentService.processBookingPayment(
                        bookingId,
                        paymentMethod,
                        paymentInput,
                        session
                );

        model.addAttribute(
                "result",
                result
        );

        model.addAttribute(
                "bookingId",
                bookingId
        );

        return "payment/result";
    }

    // =====================================================
    // PAYMENT HISTORY
    // =====================================================

    @GetMapping("/history")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String paymentHistory(
            HttpSession session,
            Model model) {

        model.addAttribute(
                "payments",
                paymentService
                        .getMyPayments(session)
        );

        return "payment/history";
    }
}