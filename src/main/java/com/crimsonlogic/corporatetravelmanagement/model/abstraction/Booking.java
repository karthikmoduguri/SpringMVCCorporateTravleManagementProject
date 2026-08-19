package com.crimsonlogic.corporatetravelmanagement.model.abstraction;

import com.crimsonlogic.corporatetravelmanagement.enums.BookingStatus;
import com.crimsonlogic.corporatetravelmanagement.enums.BookingType;
import com.crimsonlogic.corporatetravelmanagement.model.interfaces.Cancellable;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Booking implements Cancellable {

    private String bookingId;
    private String requestId;
    private String vendorId;

    private LocalDateTime bookingDate;

    private double bookingCost;

    private BookingType bookingType;

    private BookingStatus bookingStatus;

    public Booking() {
    }

    public Booking(String bookingId,
                   String requestId,
                   String vendorId,
                   LocalDateTime bookingDate,
                   double bookingCost,
                   BookingType bookingType,
                   BookingStatus bookingStatus) {

        this.bookingId = bookingId;
        this.requestId = requestId;
        this.vendorId = vendorId;
        this.bookingDate = bookingDate;
        this.bookingCost = bookingCost;
        this.bookingType = bookingType;
        this.bookingStatus = bookingStatus;
    }

    public abstract boolean book();

    public abstract double calculateCost();

    @Override
    public abstract boolean cancel(String reason);

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getVendorId() {
        return vendorId;
    }

    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getBookingCost() {
        return bookingCost;
    }

    public void setBookingCost(double bookingCost) {
        this.bookingCost = bookingCost;
    }

    public BookingType getBookingType() {
        return bookingType;
    }

    public void setBookingType(BookingType bookingType) {
        this.bookingType = bookingType;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", requestId='" + requestId + '\'' +
                ", vendorId='" + vendorId + '\'' +
                ", bookingDate=" + bookingDate +
                ", bookingCost=" + bookingCost +
                ", bookingType=" + bookingType +
                ", bookingStatus=" + bookingStatus +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Booking booking)) {
            return false;
        }
        return Objects.equals(bookingId, booking.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId);
    }
}