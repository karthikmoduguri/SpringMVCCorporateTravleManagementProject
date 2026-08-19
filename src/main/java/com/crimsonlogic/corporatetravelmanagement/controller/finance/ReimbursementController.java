package com.crimsonlogic.corporatetravelmanagement.controller.finance;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.ReimbursementStatus;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.ReimbursementException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;
import com.crimsonlogic.corporatetravelmanagement.service.finance.IExpenseService;
import com.crimsonlogic.corporatetravelmanagement.service.finance.IReimbursementService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/finance/reimbursement")
public class ReimbursementController {

    private final IReimbursementService reimbursementService;
    private final IExpenseService expenseService;


    public ReimbursementController(
            IReimbursementService reimbursementService,
            IExpenseService expenseService) {

        this.reimbursementService =
                reimbursementService;

        this.expenseService =
                expenseService;
    }


    // =========================================================
    // CREATE REIMBURSEMENT FORM
    // =========================================================

    @GetMapping("/add")
    @RequireRole({
            Role.EMPLOYEE
    })
    public String addForm(
            HttpSession session,
            Model model) {

        Reimbursement reimbursement =
                new Reimbursement();

        reimbursement.setReimbursementId(
                IdGenerator.generateReimbursementId()
        );

        /*
         * Get employee's expenses.
         */
        List<Expense> expenses =
                expenseService.getMyExpenses(
                        session
                );

        /*
         * Only expenses which are not already
         * reimbursed can be claimed.
         */
        expenses =
                expenses.stream()
                        .filter(expense ->
                                !expense.isReimbursed())
                        .collect(Collectors.toList());

        model.addAttribute(
                "reimbursement",
                reimbursement
        );

        model.addAttribute(
                "expenses",
                expenses
        );

        return "finance/reimbursement-add";
    }


    // =========================================================
    // CREATE REIMBURSEMENT
    // =========================================================

    @PostMapping("/add")
    @RequireRole({
            Role.EMPLOYEE
    })
    public String add(
            @ModelAttribute("reimbursement")
            Reimbursement reimbursement,
            HttpSession session)
            throws ReimbursementException {

        reimbursementService.createReimbursement(
                reimbursement,
                session
        );

        return "redirect:/finance/reimbursement/list";
    }


    // =========================================================
    // LIST
    // =========================================================

    @GetMapping("/list")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String list(
            HttpSession session,
            Model model) {

        model.addAttribute(
                "reimbursements",
                reimbursementService
                        .getAllReimbursements(
                                session
                        )
        );

        return "finance/reimbursement-list";
    }


    // =========================================================
    // VIEW
    // =========================================================

    @GetMapping("/view/{reimbursementId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String view(
            @PathVariable String reimbursementId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "reimbursement",
                reimbursementService
                        .searchReimbursementById(
                                reimbursementId,
                                session
                        )
                        .orElse(null)
        );

        return "finance/reimbursement-view";
    }


    // =========================================================
    // PROCESS REIMBURSEMENT FORM
    // =========================================================

    @GetMapping("/process")
    @RequireRole({
            Role.MANAGER,
            Role.ADMIN
    })
    public String processForm(
            HttpSession session,
            Model model) {

        /*
         * getAllReimbursements() already applies
         * RBAC:
         *
         * ADMIN   -> all
         * MANAGER -> own employees
         */
        List<Reimbursement> reimbursements =
                reimbursementService
                        .getAllReimbursements(
                                session
                        );

        /*
         * Only PENDING reimbursements.
         */
        reimbursements =
                reimbursements.stream()
                        .filter(reimbursement ->
                                reimbursement.getStatus()
                                        == ReimbursementStatus.PENDING)
                        .collect(Collectors.toList());

        model.addAttribute(
                "reimbursements",
                reimbursements
        );

        return "finance/reimbursement-process";
    }


    // =========================================================
    // PROCESS REIMBURSEMENT
    // =========================================================

    @PostMapping("/process")
    @RequireRole({
            Role.MANAGER,
            Role.ADMIN
    })
    public String process(
            @RequestParam("reimbursementId")
            String reimbursementId,

            @RequestParam("approvedAmount")
            double approvedAmount,

            @RequestParam("paymentMode")
            String paymentMode,

            HttpSession session)
            throws ReimbursementException,
            InvalidExpenseException {

        reimbursementService.processReimbursement(
                reimbursementId,
                approvedAmount,
                paymentMode,
                session
        );

        return "redirect:/finance/reimbursement/list";
    }
}