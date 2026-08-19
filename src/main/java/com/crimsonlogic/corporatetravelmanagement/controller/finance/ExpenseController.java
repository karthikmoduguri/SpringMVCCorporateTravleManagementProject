package com.crimsonlogic.corporatetravelmanagement.controller.finance;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.finance.InvalidExpenseException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;
import com.crimsonlogic.corporatetravelmanagement.service.finance.IExpenseService;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ITravelRequestService;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/finance/expense")
public class ExpenseController {

    private final IExpenseService expenseService;
    private final ITravelRequestService travelRequestService;


    public ExpenseController(
            IExpenseService expenseService,
            ITravelRequestService travelRequestService) {

        this.expenseService =
                expenseService;

        this.travelRequestService =
                travelRequestService;
    }


    // =========================================================
    // ADD EXPENSE FORM
    // =========================================================

    @GetMapping("/add")
    @RequireRole({
            Role.EMPLOYEE
    })
    public String addForm(
            HttpSession session,
            Model model) {

        Expense expense =
                new Expense();

        expense.setExpenseId(
                IdGenerator.generateExpenseId()
        );

        /*
         * Only logged-in employee's accessible
         * travel requests.
         */
        List<TravelRequest> travelRequests =
                travelRequestService
                        .getMyTravelRequests(session);

        model.addAttribute(
                "expense",
                expense
        );

        model.addAttribute(
                "travelRequests",
                travelRequests
        );

        return "finance/expense-add";
    }


    // =========================================================
    // SUBMIT EXPENSE
    // =========================================================

    @PostMapping("/add")
    @RequireRole({
            Role.EMPLOYEE
    })
    public String add(
            @ModelAttribute("expense")
            Expense expense,
            HttpSession session)
            throws InvalidExpenseException {

        expenseService.submitExpense(
                expense,
                session
        );

        return "redirect:/finance/expense/list";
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
                "expenses",
                expenseService.getAllExpenses(
                        session
                )
        );

        return "finance/expense-list";
    }


    // =========================================================
    // VIEW
    // =========================================================

    @GetMapping("/view/{expenseId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String view(
            @PathVariable String expenseId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "expense",
                expenseService
                        .searchExpenseById(
                                expenseId,
                                session
                        )
                        .orElse(null)
        );

        return "finance/expense-view";
    }
}