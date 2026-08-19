package com.crimsonlogic.corporatetravelmanagement.service.report;

import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {


    // =========================================================
    // MONTHLY TRAVEL REPORT
    // =========================================================

    public List<TravelRequest> generateMonthlyTravelReport(
            List<TravelRequest> requests,
            int month,
            int year) {

        return requests.stream()
                .filter(request ->
                        request.getDepartureDate().getMonthValue() == month
                                &&
                                request.getDepartureDate().getYear() == year
                )
                .toList();
    }


    // =========================================================
    // TOTAL EXPENSE REPORT
    // =========================================================

    public double generateTotalExpenseReport(
            List<Expense> expenses) {

        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }


    // =========================================================
    // DESTINATION-WISE TRAVEL REPORT
    // =========================================================

    public Map<String, Long> generateDestinationWiseReport(
            List<TravelRequest> requests) {

        return requests.stream()
                .collect(
                        Collectors.groupingBy(
                                TravelRequest::getDestination,
                                Collectors.counting()
                        )
                );
    }


    // =========================================================
    // EMPLOYEE-WISE TRIP COUNT
    // =========================================================

    public Map<String, Long> generateEmployeeTripReport(
            List<TravelRequest> requests) {

        return requests.stream()
                .collect(
                        Collectors.groupingBy(
                                TravelRequest::getEmployeeId,
                                Collectors.counting()
                        )
                );
    }


    // =========================================================
    // STATUS-WISE TRAVEL REPORT
    // =========================================================

//    public Map<String, Long> generateStatusWiseReport(
//            List<TravelRequest> requests) {
//
//        return requests.stream()
//                .collect(
//                        Collectors.groupingBy(
//                                TravelRequest::getStatus,
//                                Collectors.counting()
//                        )
//                );
//    }
}