package com.crimsonlogic.corporatetravelmanagement.model.implementations.booking;

import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class HotelBooking extends Booking {

    private String hotelName;
    private String location;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    private String roomType;
    private int numberOfRooms;
    private double costPerNight;

    public HotelBooking() {
        super();
    }

    public HotelBooking(String bookingId,
                        String requestId,
                        String vendorId,
                        LocalDateTime bookingDate,
                        double bookingCost,
                        String bookingStatus,
                        String hotelName,
                        String location,
                        LocalDate checkInDate,
                        LocalDate checkOutDate,
                        String roomType,
                        int numberOfRooms,
                        double costPerNight) {

        super(bookingId, requestId, vendorId,
                bookingDate, bookingCost, bookingStatus);

        this.hotelName = hotelName;
        this.location = location;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.roomType = roomType;
        this.numberOfRooms = numberOfRooms;
        this.costPerNight = costPerNight;
    }

    @Override
    public boolean book() {

        if ("BOOKED".equalsIgnoreCase(getBookingStatus())) {
            return false;
        }

        setBookingCost(calculateCost());
        setBookingStatus("BOOKED");

        return true;
    }

    @Override
    public boolean cancel(String reason) {

        if ("CANCELLED".equalsIgnoreCase(getBookingStatus())) {
            return false;
        }

        setBookingStatus("CANCELLED");

        return true;
    }

    @Override
    public double calculateCost() {

        long numberOfNights = calculateStayDuration();

        return numberOfNights * numberOfRooms * costPerNight;
    }

    public long calculateStayDuration() {

        if (checkInDate == null || checkOutDate == null) {
            return 0;
        }

        return ChronoUnit.DAYS.between(
                checkInDate,
                checkOutDate
        );
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public double getCostPerNight() {
        return costPerNight;
    }

    public void setCostPerNight(double costPerNight) {
        this.costPerNight = costPerNight;
    }

    @Override
    public String toString() {
        return "HotelBooking{" +
                "bookingId='" + getBookingId() + '\'' +
                ", requestId='" + getRequestId() + '\'' +
                ", vendorId='" + getVendorId() + '\'' +
                ", bookingDate=" + getBookingDate() +
                ", bookingCost=" + getBookingCost() +
                ", bookingStatus='" + getBookingStatus() + '\'' +
                ", hotelName='" + hotelName + '\'' +
                ", location='" + location + '\'' +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", roomType='" + roomType + '\'' +
                ", numberOfRooms=" + numberOfRooms +
                ", costPerNight=" + costPerNight +
                '}';
    }
}
