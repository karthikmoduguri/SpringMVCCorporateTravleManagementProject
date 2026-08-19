package com.crimsonlogic.corporatetravelmanagement.controller.travel;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.service.travel.IApprovalService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/approval")
public class ApprovalController {

    private final IApprovalService approvalService;

    public ApprovalController(
            IApprovalService approvalService) {

        this.approvalService = approvalService;
    }

    // =====================================================
    // SUBMIT FOR APPROVAL
    // =====================================================

    @PostMapping("/submit/{requestId}")
    @RequireRole({
            Role.EMPLOYEE,
            Role.MANAGER,
            Role.ADMIN
    })
    public String submit(
            @PathVariable String requestId,
            HttpSession session)
            throws Exception {

        approvalService.submitForApproval(
                requestId,
                session
        );

        return "redirect:/travel/view/"
                + requestId;
    }

    // =====================================================
    // PENDING APPROVALS
    // =====================================================

    @GetMapping("/pending")
    @RequireRole({
            Role.MANAGER,
            Role.ADMIN
    })
    public String pending(
            HttpSession session,
            Model model) {

        model.addAttribute(
                "approvals",
                approvalService
                        .getPendingApprovals(session)
        );

        return "travel/approval/pending";
    }

    // =====================================================
    // APPROVE
    // =====================================================

    @PostMapping("/approve/{requestId}")
    @RequireRole({
            Role.MANAGER,
            Role.ADMIN
    })
    public String approve(
            @PathVariable String requestId,

            @RequestParam(
                    value = "remarks",
                    required = false)
            String remarks,

            HttpSession session)
            throws Exception {

        approvalService.approveRequest(
                requestId,
                remarks,
                session
        );

        return "redirect:/approval/pending";
    }

    // =====================================================
    // REJECT
    // =====================================================

    @PostMapping("/reject/{requestId}")
    @RequireRole({
            Role.MANAGER,
            Role.ADMIN
    })
    public String reject(
            @PathVariable String requestId,

            @RequestParam(
                    value = "remarks",
                    required = false)
            String remarks,

            HttpSession session)
            throws Exception {

        approvalService.rejectRequest(
                requestId,
                remarks,
                session
        );

        return "redirect:/approval/pending";
    }
}