package com.crimsonlogic.corporatetravelmanagement.application;

import com.crimsonlogic.corporatetravelmanagement.configuration.MyBatisUtil;
import com.crimsonlogic.corporatetravelmanagement.utility.authentication.PasswordUtility;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;

public class DataInitializer {

    public static void main(String[] args) {

        System.out.println();
        System.out.println("==========================================");
        System.out.println("      CORPORATE TRAVEL DATA INITIALIZER");
        System.out.println("==========================================");

        SqlSessionFactory factory =
                MyBatisUtil.getSqlSessionFactory();

        if (factory == null) {

            System.out.println(
                    "Unable to create SqlSessionFactory."
            );

            return;
        }

        try (SqlSession session =
                     factory.openSession()) {

            Connection connection =
                    session.getConnection();

            // =================================================
            // 1. CLEAR EXISTING DATA
            // =================================================

            resetDatabase(connection);

            // =================================================
            // 2. DEPARTMENTS
            // =================================================

            insertDepartments(connection);

            // =================================================
            // 3. USERS
            // =================================================

            insertAdmin(connection);

            insertManagers(connection);

            insertEmployees(connection);

            // =================================================
            // 4. TRAVEL POLICIES
            // =================================================

            insertTravelPolicies(connection);

            // =================================================
            // 5. TRAVEL REQUESTS
            // =================================================

            insertTravelRequests(connection);

            // =================================================
            // 6. APPROVALS
            // =================================================

            insertApprovals(connection);

            // =================================================
            // 7. BOOKINGS
            // =================================================

            insertBookings(connection);

            // =================================================
            // 8. ITINERARIES
            // =================================================

            insertItineraries(connection);

            // =================================================
            // 9. EXPENSES
            // =================================================

            insertExpenses(connection);

            // =================================================
            // 10. REIMBURSEMENTS
            // =================================================

            insertReimbursements(connection);

            // =================================================
            // COMMIT
            // =================================================

            session.commit();

            System.out.println();
            System.out.println("==========================================");
            System.out.println(" DATABASE INITIALIZATION COMPLETED");
            System.out.println("==========================================");

            System.out.println();
            System.out.println("Login credentials:");
            System.out.println("------------------------------------------");
            System.out.println("Admin    : admin / Admin@123");
            System.out.println("Manager1 : manager1 / Manager@123");
            System.out.println("Manager2 : manager2 / Manager@123");
            System.out.println("Employee1: emp1 / Employee@123");
            System.out.println("Employee2: emp2 / Employee@123");
            System.out.println("Employee3: emp3 / Employee@123");
            System.out.println("Employee4: emp4 / Employee@123");
            System.out.println("------------------------------------------");

        } catch (Exception e) {

            e.printStackTrace();

            System.out.println();
            System.out.println(
                    "DATABASE INITIALIZATION FAILED."
            );
        }
    }


    // =========================================================
    // RESET DATABASE
    // =========================================================

    private static void resetDatabase(
            Connection connection)
            throws Exception {

        try (Statement statement =
                     connection.createStatement()) {

            statement.execute(
                    "SET FOREIGN_KEY_CHECKS = 0"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE reimbursements"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE expenses"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE bookings"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE itineraries"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE approvals"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE travel_requests"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE travel_policies"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE users"
            );

            statement.executeUpdate(
                    "TRUNCATE TABLE departments"
            );

            statement.execute(
                    "SET FOREIGN_KEY_CHECKS = 1"
            );
        }

        System.out.println(
                "Existing data cleared successfully."
        );
    }


    // =========================================================
    // DEPARTMENTS
    // =========================================================

    private static void insertDepartments(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO departments
                (
                    department_id,
                    department_name,
                    location,
                    travel_budget,
                    active
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            insertDepartment(
                    ps,
                    "DEP7K2M4Q",
                    "Technology",
                    "Bangalore",
                    500000,
                    true
            );

            insertDepartment(
                    ps,
                    "DEPA8N3XZ",
                    "Finance",
                    "Mumbai",
                    300000,
                    true
            );

            insertDepartment(
                    ps,
                    "DEPB6P4RT",
                    "Human Resources",
                    "Hyderabad",
                    250000,
                    true
            );
        }

        System.out.println(
                "Departments inserted."
        );
    }


    private static void insertDepartment(
            PreparedStatement ps,
            String departmentId,
            String departmentName,
            String location,
            double travelBudget,
            boolean active)
            throws Exception {

        ps.setString(1, departmentId);
        ps.setString(2, departmentName);
        ps.setString(3, location);
        ps.setDouble(4, travelBudget);
        ps.setBoolean(5, active);

        ps.executeUpdate();
    }


    // =========================================================
    // ADMIN
    // =========================================================

    private static void insertAdmin(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO users
                (
                    user_id,
                    username,
                    password,
                    name,
                    email,
                    mobile_number,
                    role,
                    active
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, "ADM7K2M4Q");
            ps.setString(2, "admin");

            ps.setString(
                    3,
                    hashPassword("Admin@123")
            );

            ps.setString(
                    4,
                    "System Admin"
            );

            ps.setString(
                    5,
                    "admin@company.com"
            );

            ps.setString(
                    6,
                    "9876543210"
            );

            ps.setString(
                    7,
                    "ADMIN"
            );

            ps.setBoolean(8, true);

            ps.executeUpdate();
        }

        System.out.println(
                "Admin inserted."
        );
    }


    // =========================================================
    // MANAGERS
    // =========================================================

    private static void insertManagers(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO users
                (
                    user_id,
                    username,
                    password,
                    name,
                    email,
                    mobile_number,
                    designation,
                    role,
                    manager_id,
                    department_id,
                    active
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            insertManager(
                    ps,
                    "MAN4J5NUC",
                    "manager1",
                    "Manager@123",
                    "Ravi Kumar",
                    "manager1@company.com",
                    "9876543211",
                    "Technology Manager",
                    "DEP7K2M4Q"
            );

            insertManager(
                    ps,
                    "MAN8P2LXA",
                    "manager2",
                    "Manager@123",
                    "Arjun Reddy",
                    "manager2@company.com",
                    "9876543212",
                    "Finance Manager",
                    "DEPA8N3XZ"
            );
        }

        System.out.println(
                "Managers inserted."
        );
    }


    private static void insertManager(
            PreparedStatement ps,
            String userId,
            String username,
            String password,
            String name,
            String email,
            String mobile,
            String designation,
            String departmentId)
            throws Exception {

        ps.setString(1, userId);
        ps.setString(2, username);

        ps.setString(
                3,
                hashPassword(password)
        );

        ps.setString(4, name);
        ps.setString(5, email);
        ps.setString(6, mobile);
        ps.setString(7, designation);

        ps.setString(
                8,
                "MANAGER"
        );

        /*
         * Managers do not report to another manager.
         */
        ps.setNull(
                9,
                java.sql.Types.VARCHAR
        );

        ps.setString(
                10,
                departmentId
        );

        ps.setBoolean(11, true);

        ps.executeUpdate();
    }


    // =========================================================
    // EMPLOYEES
    // =========================================================

    private static void insertEmployees(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO users
                (
                    user_id,
                    username,
                    password,
                    name,
                    email,
                    mobile_number,
                    designation,
                    role,
                    manager_id,
                    department_id,
                    active
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            // =================================================
            // MANAGER 1 -> EMPLOYEE 1
            // =================================================

            insertEmployee(
                    ps,
                    "EMP2K7PQA",
                    "emp1",
                    "Employee@123",
                    "Karthik Rao",
                    "emp1@company.com",
                    "9876543213",
                    "Software Engineer",
                    "MAN4J5NUC",
                    "DEP7K2M4Q"
            );

            // =================================================
            // MANAGER 1 -> EMPLOYEE 2
            // =================================================

            insertEmployee(
                    ps,
                    "EMP5L9XRT",
                    "emp2",
                    "Employee@123",
                    "Priya Sharma",
                    "emp2@company.com",
                    "9876543214",
                    "Software Engineer",
                    "MAN4J5NUC",
                    "DEP7K2M4Q"
            );

            // =================================================
            // MANAGER 2 -> EMPLOYEE 3
            // =================================================

            insertEmployee(
                    ps,
                    "EMP8Q3NZA",
                    "emp3",
                    "Employee@123",
                    "Rahul Verma",
                    "emp3@company.com",
                    "9876543215",
                    "Financial Analyst",
                    "MAN8P2LXA",
                    "DEPA8N3XZ"
            );

            // =================================================
            // MANAGER 2 -> EMPLOYEE 4
            // =================================================

            insertEmployee(
                    ps,
                    "EMP6T4BKM",
                    "emp4",
                    "Employee@123",
                    "Anjali Singh",
                    "emp4@company.com",
                    "9876543216",
                    "Financial Analyst",
                    "MAN8P2LXA",
                    "DEPA8N3XZ"
            );
        }

        System.out.println(
                "Employees inserted."
        );
    }


    private static void insertEmployee(
            PreparedStatement ps,
            String userId,
            String username,
            String password,
            String name,
            String email,
            String mobile,
            String designation,
            String managerId,
            String departmentId)
            throws Exception {

        ps.setString(1, userId);
        ps.setString(2, username);

        ps.setString(
                3,
                hashPassword(password)
        );

        ps.setString(4, name);
        ps.setString(5, email);
        ps.setString(6, mobile);
        ps.setString(7, designation);
        ps.setString(8, "EMPLOYEE");
        ps.setString(9, managerId);
        ps.setString(10, departmentId);
        ps.setBoolean(11, true);

        ps.executeUpdate();
    }


    // =========================================================
    // TRAVEL POLICIES
    // =========================================================

    private static void insertTravelPolicies(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO travel_policies
                (
                    policy_id,
                    department_id,
                    max_trip_budget,
                    active
                )
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            insertPolicy(
                    ps,
                    "POL7K2M4Q",
                    "DEP7K2M4Q",
                    100000,
                    true
            );

            insertPolicy(
                    ps,
                    "POL8P3LXA",
                    "DEPA8N3XZ",
                    75000,
                    true
            );

            insertPolicy(
                    ps,
                    "POL5T9BKC",
                    "DEPB6P4RT",
                    60000,
                    true
            );
        }

        System.out.println(
                "Travel policies inserted."
        );
    }


    private static void insertPolicy(
            PreparedStatement ps,
            String policyId,
            String departmentId,
            double maxBudget,
            boolean active)
            throws Exception {

        ps.setString(1, policyId);
        ps.setString(2, departmentId);
        ps.setDouble(3, maxBudget);
        ps.setBoolean(4, active);

        ps.executeUpdate();
    }


    // =========================================================
    // TRAVEL REQUESTS
    // =========================================================

    private static void insertTravelRequests(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO travel_requests
                (
                    request_id,
                    employee_id,
                    source,
                    destination,
                    purpose,
                    request_date,
                    departure_date,
                    return_date,
                    estimated_cost,
                    actual_cost,
                    priority,
                    status,
                    policy_violated,
                    cancellation_reason
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            // EMP1 - MANAGER1 - APPROVED

            insertTravelRequest(
                    ps,
                    "TR7K2M4Q",
                    "EMP2K7PQA",
                    "Bangalore",
                    "Hyderabad",
                    "Client Meeting",
                    LocalDate.of(2026, 8, 3),
                    LocalDate.of(2026, 8, 15),
                    LocalDate.of(2026, 8, 18),
                    18000,
                    0,
                    2,
                    "APPROVED",
                    false,
                    null
            );

            // EMP2 - MANAGER1 - PENDING

            insertTravelRequest(
                    ps,
                    "TR8P3LXA",
                    "EMP5L9XRT",
                    "Bangalore",
                    "Delhi",
                    "Technology Conference",
                    LocalDate.of(2026, 8, 5),
                    LocalDate.of(2026, 8, 20),
                    LocalDate.of(2026, 8, 23),
                    30000,
                    0,
                    1,
                    "PENDING",
                    false,
                    null
            );

            // EMP3 - MANAGER2 - APPROVED

            insertTravelRequest(
                    ps,
                    "TR5T9BKC",
                    "EMP8Q3NZA",
                    "Mumbai",
                    "Pune",
                    "Finance Audit",
                    LocalDate.of(2026, 8, 4),
                    LocalDate.of(2026, 8, 16),
                    LocalDate.of(2026, 8, 17),
                    12000,
                    0,
                    2,
                    "APPROVED",
                    false,
                    null
            );

            // EMP4 - MANAGER2 - PENDING

            insertTravelRequest(
                    ps,
                    "TR6Q4NMB",
                    "EMP6T4BKM",
                    "Mumbai",
                    "Chennai",
                    "Finance Workshop",
                    LocalDate.of(2026, 8, 6),
                    LocalDate.of(2026, 8, 25),
                    LocalDate.of(2026, 8, 27),
                    22000,
                    0,
                    3,
                    "PENDING",
                    false,
                    null
            );
        }

        System.out.println(
                "Travel requests inserted."
        );
    }


    private static void insertTravelRequest(
            PreparedStatement ps,
            String requestId,
            String employeeId,
            String source,
            String destination,
            String purpose,
            LocalDate requestDate,
            LocalDate departureDate,
            LocalDate returnDate,
            double estimatedCost,
            double actualCost,
            int priority,
            String status,
            boolean policyViolated,
            String cancellationReason)
            throws Exception {

        ps.setString(1, requestId);
        ps.setString(2, employeeId);
        ps.setString(3, source);
        ps.setString(4, destination);
        ps.setString(5, purpose);

        ps.setDate(
                6,
                Date.valueOf(requestDate)
        );

        ps.setDate(
                7,
                Date.valueOf(departureDate)
        );

        ps.setDate(
                8,
                Date.valueOf(returnDate)
        );

        ps.setDouble(9, estimatedCost);
        ps.setDouble(10, actualCost);
        ps.setInt(11, priority);
        ps.setString(12, status);
        ps.setBoolean(13, policyViolated);
        ps.setString(14, cancellationReason);

        ps.executeUpdate();
    }


    // =========================================================
    // APPROVALS
    // =========================================================

    private static void insertApprovals(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO approvals
                (
                    approval_id,
                    request_id,
                    approver_id,
                    priority,
                    remarks,
                    requested_at,
                    action_date,
                    status
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            // TR7K2M4Q -> MANAGER1 -> APPROVED

            insertApproval(
                    ps,
                    "APR7K2M4Q",
                    "TR7K2M4Q",
                    "MAN4J5NUC",
                    2,
                    "Approved for client meeting.",
                    "2026-08-03 10:00:00",
                    "2026-08-04 11:00:00",
                    "APPROVED"
            );

            // TR8P3LXA -> MANAGER1 -> PENDING

            insertApproval(
                    ps,
                    "APR8P3LXA",
                    "TR8P3LXA",
                    "MAN4J5NUC",
                    1,
                    "Waiting for manager approval.",
                    "2026-08-05 10:00:00",
                    null,
                    "PENDING"
            );

            // TR5T9BKC -> MANAGER2 -> APPROVED

            insertApproval(
                    ps,
                    "APR5T9BKC",
                    "TR5T9BKC",
                    "MAN8P2LXA",
                    2,
                    "Approved for audit.",
                    "2026-08-04 10:00:00",
                    "2026-08-05 10:30:00",
                    "APPROVED"
            );

            // TR6Q4NMB -> MANAGER2 -> PENDING

            insertApproval(
                    ps,
                    "APR6Q4NMB",
                    "TR6Q4NMB",
                    "MAN8P2LXA",
                    3,
                    "Pending manager review.",
                    "2026-08-06 10:00:00",
                    null,
                    "PENDING"
            );
        }

        System.out.println(
                "Approvals inserted."
        );
    }


    private static void insertApproval(
            PreparedStatement ps,
            String approvalId,
            String requestId,
            String approverId,
            int priority,
            String remarks,
            String requestedAt,
            String actionDate,
            String status)
            throws Exception {

        ps.setString(1, approvalId);
        ps.setString(2, requestId);
        ps.setString(3, approverId);
        ps.setInt(4, priority);
        ps.setString(5, remarks);

        ps.setTimestamp(
                6,
                Timestamp.valueOf(requestedAt)
        );

        if (actionDate == null) {

            ps.setNull(
                    7,
                    java.sql.Types.TIMESTAMP
            );

        } else {

            ps.setTimestamp(
                    7,
                    Timestamp.valueOf(actionDate)
            );
        }

        ps.setString(8, status);

        ps.executeUpdate();
    }


    // =========================================================
    // BOOKINGS
    // =========================================================

    private static void insertBookings(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO bookings
                (
                    booking_id,
                    request_id,
                    booking_type,
                    vendor_id,
                    booking_date,
                    booking_cost,
                    booking_status,
                    airline,
                    flight_number,
                    source,
                    destination,
                    departure_time,
                    arrival_time,
                    travel_class,
                    seat_number
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            insertFlightBooking(
                    ps,
                    "BKG7K2M4Q",
                    "TR7K2M4Q",
                    "VEND001",
                    17500,
                    "INDIGO",
                    "6E123",
                    "Bangalore",
                    "Hyderabad",
                    "2026-08-15 09:00:00",
                    "2026-08-15 10:15:00",
                    "ECONOMY",
                    "12A"
            );

            insertFlightBooking(
                    ps,
                    "BKG5T9BKC",
                    "TR5T9BKC",
                    "VEND002",
                    11000,
                    "AIR INDIA",
                    "AI456",
                    "Mumbai",
                    "Pune",
                    "2026-08-16 08:30:00",
                    "2026-08-16 09:30:00",
                    "ECONOMY",
                    "14B"
            );
        }

        System.out.println(
                "Bookings inserted."
        );
    }


    private static void insertFlightBooking(
            PreparedStatement ps,
            String bookingId,
            String requestId,
            String vendorId,
            double bookingCost,
            String airline,
            String flightNumber,
            String source,
            String destination,
            String departureTime,
            String arrivalTime,
            String travelClass,
            String seatNumber)
            throws Exception {

        ps.setString(1, bookingId);
        ps.setString(2, requestId);
        ps.setString(3, "FLIGHT");
        ps.setString(4, vendorId);

        ps.setTimestamp(
                5,
                Timestamp.valueOf(
                        "2026-08-09 10:00:00"
                )
        );

        ps.setDouble(6, bookingCost);
        ps.setString(7, "BOOKED");

        ps.setString(8, airline);
        ps.setString(9, flightNumber);
        ps.setString(10, source);
        ps.setString(11, destination);

        ps.setTimestamp(
                12,
                Timestamp.valueOf(departureTime)
        );

        ps.setTimestamp(
                13,
                Timestamp.valueOf(arrivalTime)
        );

        ps.setString(14, travelClass);
        ps.setString(15, seatNumber);

        ps.executeUpdate();
    }


    // =========================================================
    // ITINERARIES
    // =========================================================

    private static void insertItineraries(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO itineraries
                (
                    itinerary_id,
                    request_id,
                    generated_date
                )
                VALUES (?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            insertItinerary(
                    ps,
                    "ITI7K2M4Q",
                    "TR7K2M4Q"
            );

            insertItinerary(
                    ps,
                    "ITI5T9BKC",
                    "TR5T9BKC"
            );
        }

        System.out.println(
                "Itineraries inserted."
        );
    }


    private static void insertItinerary(
            PreparedStatement ps,
            String itineraryId,
            String requestId)
            throws Exception {

        ps.setString(1, itineraryId);
        ps.setString(2, requestId);

        ps.setTimestamp(
                3,
                Timestamp.valueOf(
                        "2026-08-09 12:00:00"
                )
        );

        ps.executeUpdate();
    }


    // =========================================================
    // EXPENSES
    // =========================================================

    private static void insertExpenses(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO expenses
                (
                    expense_id,
                    request_id,
                    employee_id,
                    category,
                    expense_date,
                    amount,
                    description,
                    receipt_number,
                    reimbursed,
                    status
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            // EMP1 expense

            insertExpense(
                    ps,
                    "EXP7K2M4Q",
                    "TR7K2M4Q",
                    "EMP2K7PQA",
                    "FOOD",
                    "2026-08-16",
                    2500,
                    "Client dinner",
                    "REC7K2M4Q",
                    true,
                    "REIMBURSED"
            );

            // EMP3 expense

            insertExpense(
                    ps,
                    "EXP5T9BKC",
                    "TR5T9BKC",
                    "EMP8Q3NZA",
                    "TRANSPORT",
                    "2026-08-16",
                    1800,
                    "Airport transport",
                    "REC5T9BKC",
                    false,
                    "SUBMITTED"
            );
        }

        System.out.println(
                "Expenses inserted."
        );
    }


    private static void insertExpense(
            PreparedStatement ps,
            String expenseId,
            String requestId,
            String employeeId,
            String category,
            String expenseDate,
            double amount,
            String description,
            String receiptNumber,
            boolean reimbursed,
            String status)
            throws Exception {

        ps.setString(1, expenseId);
        ps.setString(2, requestId);
        ps.setString(3, employeeId);
        ps.setString(4, category);

        ps.setDate(
                5,
                Date.valueOf(expenseDate)
        );

        ps.setDouble(6, amount);
        ps.setString(7, description);
        ps.setString(8, receiptNumber);
        ps.setBoolean(9, reimbursed);
        ps.setString(10, status);

        ps.executeUpdate();
    }


    // =========================================================
    // REIMBURSEMENTS
    // =========================================================

    private static void insertReimbursements(
            Connection connection)
            throws Exception {

        String sql =
                """
                INSERT INTO reimbursements
                (
                    reimbursement_id,
                    expense_id,
                    employee_id,
                    claimed_amount,
                    approved_amount,
                    submitted_date,
                    due_date,
                    processed_date,
                    payment_mode,
                    status
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            insertReimbursement(
                    ps,
                    "REI7K2M4Q",
                    "EXP7K2M4Q",
                    "EMP2K7PQA",
                    2500,
                    2500,
                    "2026-08-17",
                    "2026-08-25",
                    "2026-08-18",
                    "BANK",
                    "PROCESSED"
            );
        }

        System.out.println(
                "Reimbursements inserted."
        );
    }


    private static void insertReimbursement(
            PreparedStatement ps,
            String reimbursementId,
            String expenseId,
            String employeeId,
            double claimedAmount,
            double approvedAmount,
            String submittedDate,
            String dueDate,
            String processedDate,
            String paymentMode,
            String status)
            throws Exception {

        ps.setString(1, reimbursementId);
        ps.setString(2, expenseId);
        ps.setString(3, employeeId);
        ps.setDouble(4, claimedAmount);
        ps.setDouble(5, approvedAmount);

        ps.setDate(
                6,
                Date.valueOf(submittedDate)
        );

        ps.setDate(
                7,
                Date.valueOf(dueDate)
        );

        ps.setDate(
                8,
                Date.valueOf(processedDate)
        );

        ps.setString(9, paymentMode);
        ps.setString(10, status);

        ps.executeUpdate();
    }


    // =========================================================
    // PASSWORD
    // =========================================================

    private static String hashPassword(
            String password) {

        return PasswordUtility.hashPassword(
                password
        );
    }
}