package com.crimsonlogic.corporatetravelmanagement.service.report;

import com.crimsonlogic.corporatetravelmanagement.enums.TravelRequestStatus;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.booking.FlightBooking;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.employee.Employee;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Expense;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.finance.Reimbursement;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Approval;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.Itinerary;
import com.crimsonlogic.corporatetravelmanagement.model.implementations.travel.TravelRequest;

import java.util.Collections;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TravelAnalyticsService {


    // =========================================================
    // HELPER - TRIP COST
    // actualCost is initially 0, so estimatedCost is used
    // until actual cost is available.
    // =========================================================

    private double getTripCost(TravelRequest request) {

        return request.getActualCost() > 0
                ? request.getActualCost()
                : request.getEstimatedCost();
    }


    // =========================================================
    // TRAVEL ANALYTICS
    // Tasks: 1, 3, 4, 6, 7, 11, 13, 18, 19, 20, 23, 25
    // =========================================================

    public List<TravelRequest> getApprovedRequests(
            List<TravelRequest> requests) {

        return requests.stream()
                .filter(request ->
                        request.getStatus()

                                == TravelRequestStatus.APPROVED)
                .toList();
    }


    public List<TravelRequest> filterByDestination(
            List<TravelRequest> requests,
            String destination) {

        return requests.stream()
                .filter(request ->
                        request.getDestination()
                                .equalsIgnoreCase(destination))
                .toList();
    }


    public List<TravelRequest> getCancelledTrips(
            List<TravelRequest> requests) {

        return requests.stream()
                .filter(request ->
                        request.getStatus()

                                == TravelRequestStatus.CANCELLED)
                .toList();
    }


    public List<TravelRequest> sortTripsByDepartureDate(
            List<TravelRequest> requests) {

        return requests.stream()
                .sorted(
                        Comparator.comparing(
                                TravelRequest::getDepartureDate))
                .toList();
    }


    public List<TravelRequest> getTopFiveExpensiveTrips(
            List<TravelRequest> requests) {

        return requests.stream()
                .sorted(
                        Comparator.comparingDouble(
                                this::getTripCost
                        ).reversed()
                )
                .limit(5)
                .toList();
    }


    public double getAverageTripCost(
            List<TravelRequest> requests) {

        return requests.stream()
                .mapToDouble(this::getTripCost)
                .average()
                .orElse(0.0);
    }


    public Map<String, List<TravelRequest>>
    groupTripsByDestination(List<TravelRequest> requests) {

        return requests.stream()
                .collect(
                        Collectors.groupingBy(
                                TravelRequest::getDestination)
                );
    }


    public Map<String, Long> countTripsPerEmployee(
            List<TravelRequest> requests) {

        return requests.stream()
                .collect(
                        Collectors.groupingBy(
                                TravelRequest::getEmployeeId,
                                Collectors.counting()
                        )
                );
    }


    public Optional<String> getFrequentTraveler(
            List<TravelRequest> requests) {

        return countTripsPerEmployee(requests)
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }


    public Optional<String> getMostVisitedDestination(
            List<TravelRequest> requests) {

        return requests.stream()
                .collect(
                        Collectors.groupingBy(
                                TravelRequest::getDestination,
                                Collectors.counting()
                        )
                )
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }


    public List<String> getDistinctDestinations(
            List<TravelRequest> requests) {

        return requests.stream()
                .map(TravelRequest::getDestination)
                .distinct()
                .toList();
    }


    public Optional<TravelRequest> getEarliestTrip(
            List<TravelRequest> requests) {

        return requests.stream()
                .min(
                        Comparator.comparing(
                                TravelRequest::getDepartureDate)
                );
    }


    public List<TravelRequest> findPolicyViolations(
            List<TravelRequest> requests) {

        return requests.stream()
                .filter(TravelRequest::isPolicyViolated)
                .toList();
    }


    // =========================================================
    // EMPLOYEE ANALYTICS
    // Tasks: 5, 14, 16, 27, 34
    // =========================================================

    public List<Employee> sortEmployeesByTravelCost(
            List<Employee> employees,
            List<TravelRequest> requests) {

        return employees.stream()
                .sorted(
                        Comparator.comparingDouble(
                                (Employee employee) ->
                                        getEmployeeTravelCost(
                                                employee.getEmployeeId(),
                                                requests
                                        )
                        ).reversed()
                )
                .toList();
    }


    private double getEmployeeTravelCost(
            String employeeId,
            List<TravelRequest> requests) {

        return requests.stream()
                .filter(request ->
                        request.getEmployeeId()
                                .equalsIgnoreCase(employeeId))
                .mapToDouble(this::getTripCost)
                .sum();
    }


    public Map<String, List<Employee>>
    groupEmployeesByDepartment(List<Employee> employees) {

        return employees.stream()
                .filter(employee ->
                        employee.getDepartment() != null)
                .collect(
                        Collectors.groupingBy(
                                employee ->
                                        employee.getDepartment()
                                                .getDepartmentName()
                        )
                );
    }


    public String joinEmployeeNames(
            List<Employee> employees) {

        return employees.stream()
                .map(Employee::getEmployeeName)
                .collect(Collectors.joining(", "));
    }


    public Map<String, Double> getDepartmentWiseTravelSpend(
            List<Employee> employees,
            List<TravelRequest> requests) {

        Map<String, String> employeeDepartment =
                employees.stream()
                        .filter(employee ->
                                employee.getDepartment() != null)
                        .collect(
                                Collectors.toMap(
                                        Employee::getEmployeeId,
                                        employee ->
                                                employee.getDepartment()
                                                        .getDepartmentName()
                                )
                        );


        return requests.stream()
                .filter(request ->
                        employeeDepartment.containsKey(
                                request.getEmployeeId()))
                .collect(
                        Collectors.groupingBy(

                                request ->
                                        employeeDepartment.get(
                                                request.getEmployeeId()),

                                Collectors.summingDouble(
                                        this::getTripCost)
                        )
                );
    }


    // =========================================================
    // EXPENSE & REIMBURSEMENT ANALYTICS
    // Tasks: 8, 9, 10, 12, 15, 24, 26, 28
    // =========================================================

    public Optional<Expense> getLowestExpense(
            List<Expense> expenses) {

        return expenses.stream()
                .min(
                        Comparator.comparingDouble(
                                Expense::getAmount)
                );
    }


    public Optional<Reimbursement> getHighestReimbursement(
            List<Reimbursement> reimbursements) {

        return reimbursements.stream()
                .max(
                        Comparator.comparingDouble(
                                Reimbursement::getApprovedAmount)
                );
    }


    public double getTotalTravelExpenses(
            List<Expense> expenses) {

        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }


    public double getTotalReimbursements(
            List<Reimbursement> reimbursements) {

        return reimbursements.stream()
                .mapToDouble(
                        Reimbursement::getApprovedAmount)
                .sum();
    }


    public Map<String, List<Expense>>
    groupExpensesByCategory(List<Expense> expenses) {

        return expenses.stream()
                .collect(
                        Collectors.groupingBy(
                                Expense::getCategory)
                );
    }


    public List<Reimbursement> findOverdueReimbursements(
            List<Reimbursement> reimbursements) {

        return reimbursements.stream()
                .filter(Reimbursement::isOverdue)
                .toList();
    }


    public Map<Boolean, List<Expense>>
    partitionExpensesByReimbursement(
            List<Expense> expenses) {

        return expenses.stream()
                .collect(
                        Collectors.partitioningBy(
                                Expense::isReimbursed)
                );
    }


    public DoubleSummaryStatistics getExpenseStatistics(
            List<Expense> expenses) {

        return expenses.stream()
                .collect(
                        Collectors.summarizingDouble(
                                Expense::getAmount)
                );
    }


    // =========================================================
    // BOOKING ANALYTICS
    // Tasks: 17, 21, 22
    // =========================================================

    public Map<String, Long> countBookingsPerVendor(
            List<Booking> bookings) {

        return bookings.stream()
                .collect(
                        Collectors.groupingBy(
                                Booking::getVendorId,
                                Collectors.counting()
                        )
                );
    }


    public List<String> getDistinctAirlines(
            List<Booking> bookings) {

        return bookings.stream()

                .filter(booking ->
                        booking instanceof FlightBooking)

                .map(booking ->
                        ((FlightBooking) booking)
                                .getAirline())

                .distinct()
                .toList();
    }


    public Optional<Booking> getLatestBooking(
            List<Booking> bookings) {

        return bookings.stream()
                .max(
                        Comparator.comparing(
                                Booking::getBookingDate)
                );
    }


    // =========================================================
    // APPROVAL ANALYTICS
    // Tasks: 2, 29
    // =========================================================

    public List<Approval> getPendingApprovals(
            List<Approval> approvals) {

        return approvals.stream()
                .filter(Approval::isPending)
                .toList();
    }


    public boolean hasPendingApprovals(
            List<Approval> approvals) {

        return approvals.stream()
                .anyMatch(Approval::isPending);
    }


    // =========================================================
    // OTHER STREAM TASKS
    // Tasks: 30, 31, 32, 33
    // =========================================================

    public boolean areAllTripsCompleted(
            List<TravelRequest> requests) {

        return requests.stream()
                .allMatch(request ->
                        request.getStatus()

                                == TravelRequestStatus.COMPLETED
                );
    }


    public List<Booking> getAllItinerarySegments(
            List<Itinerary> itineraries) {

        return itineraries.stream()
                .flatMap(itinerary ->
                        itinerary.getSegments().stream())
                .toList();
    }


    public List<TravelRequest> getImmutableTripList(
            List<TravelRequest> requests) {

        return requests.stream()
                .collect(
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                Collections::unmodifiableList
                        )
                );
    }


    public Optional<TravelRequest> findRequestById(
            List<TravelRequest> requests,
            String requestId) {

        return requests.stream()
                .filter(request ->
                        request.getRequestId()
                                .equalsIgnoreCase(requestId))
                .findFirst();
    }


    // =========================================================
    // TASK 35
    // SEQUENTIAL VS PARALLEL STREAM
    // Kept for concept demonstration.
    // No separate menu option required.
    // =========================================================

    public void compareSequentialAndParallel(
            List<TravelRequest> requests) {

        long sequentialStart =
                System.nanoTime();

        double sequentialTotal =
                requests.stream()
                        .mapToDouble(this::getTripCost)
                        .sum();

        long sequentialTime =
                System.nanoTime() - sequentialStart;


        long parallelStart =
                System.nanoTime();

        double parallelTotal =
                requests.parallelStream()
                        .mapToDouble(this::getTripCost)
                        .sum();

        long parallelTime =
                System.nanoTime() - parallelStart;


        System.out.println(
                "Sequential Total: " + sequentialTotal);

        System.out.println(
                "Sequential Time: "
                        + sequentialTime + " ns");


        System.out.println(
                "Parallel Total: " + parallelTotal);

        System.out.println(
                "Parallel Time: "
                        + parallelTime + " ns");
    }
}