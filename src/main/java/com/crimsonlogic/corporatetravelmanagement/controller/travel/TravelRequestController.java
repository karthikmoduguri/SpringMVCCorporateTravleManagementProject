package com.crimsonlogic.corporatetravelmanagement.controller.travel;

import com.crimsonlogic.corporatetravelmanagement.authorization.RequireRole;
import com.crimsonlogic.corporatetravelmanagement.enums.Role;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.common.InvalidDataException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelDateException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.InvalidTravelStatusException;
import com.crimsonlogic.corporatetravelmanagement.exceptionhandling.travel.TravelRequestNotFoundException;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.authentication.LoginUser;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;
import com.crimsonlogic.corporatetravelmanagement.service.travel.ITravelRequestService;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.WebSessionManager;
import com.crimsonlogic.corporatetravelmanagement.utility.common.IdGenerator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDate;

@Controller
@RequestMapping("/travel")
public class TravelRequestController {

    private final ITravelRequestService travelRequestService;

    public TravelRequestController(
            ITravelRequestService travelRequestService) {

        this.travelRequestService =
                travelRequestService;
    }


    @GetMapping("/add")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String addForm(Model model) {

        model.addAttribute(
                "travelRequest",
                new TravelRequest()
        );

        return "travel/add";
    }


    @PostMapping("/add")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String add(
            @ModelAttribute("travelRequest")
            TravelRequest request,
            HttpSession session)
            throws InvalidDataException,
            InvalidTravelDateException {

        LoginUser user =
                WebSessionManager
                        .getCurrentUser(session);

        request.setRequestId(
                IdGenerator.generateTravelRequestId()
        );

        request.setEmployeeId(
                user.getUserId()
        );

        request.setRequestDate(
                LocalDate.now()
        );

        travelRequestService
                .createTravelRequest(request);

        return "redirect:/travel/list";
    }


    @GetMapping("/list")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String list(
            HttpSession session,
            Model model) {

        model.addAttribute(
                "travelRequests",
                travelRequestService
                        .getAllTravelRequests(session)
        );

        return "travel/list";
    }


    @GetMapping("/search")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String searchForm() {

        return "travel/search";
    }


    @GetMapping("/search/result")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String search(
            @RequestParam String requestId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "travelRequest",
                travelRequestService
                        .searchRequestById(
                                requestId,
                                session
                        )
                        .orElse(null)
        );

        return "travel/search";
    }


    @GetMapping("/my")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String myRequests(
            HttpSession session,
            Model model) {

        model.addAttribute(
                "travelRequests",
                travelRequestService
                        .getMyTravelRequests(session)
        );

        return "travel/my";
    }


    @GetMapping("/history")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String history(
            HttpSession session,
            Model model) {

        LoginUser user =
                WebSessionManager
                        .getCurrentUser(session);

        model.addAttribute(
                "travelRequests",
                travelRequestService
                        .getTravelHistory(
                                user.getUserId(),
                                session
                        )
        );

        return "travel/history";
    }


    @GetMapping("/edit/{requestId}")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String editForm(
            @PathVariable String requestId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "travelRequest",
                travelRequestService
                        .searchRequestById(
                                requestId,
                                session
                        )
                        .orElse(null)
        );

        return "travel/edit";
    }


    @PostMapping("/update")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String update(
            @ModelAttribute("travelRequest")
            TravelRequest request,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidDataException,
            InvalidTravelDateException {

        travelRequestService
                .updateTravelRequest(
                        request,
                        session
                );

        return "redirect:/travel/list";
    }


    @PostMapping("/cancel/{requestId}")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String cancel(
            @PathVariable String requestId,
            @RequestParam String reason,
            HttpSession session)
            throws TravelRequestNotFoundException,
            InvalidTravelStatusException,
            InvalidDataException {

        travelRequestService
                .cancelTravel(
                        requestId,
                        reason,
                        session
                );

        return "redirect:/travel/list";
    }



    @GetMapping("/view/{requestId}")
    @RequireRole({
            Role.ADMIN,
            Role.MANAGER,
            Role.EMPLOYEE
    })
    public String view(
            @PathVariable String requestId,
            HttpSession session,
            Model model) {

        model.addAttribute(
                "travelRequest",
                travelRequestService
                        .searchRequestById(
                                requestId,
                                session
                        )
                        .orElse(null)
        );

        return "travel/view";
    }
}