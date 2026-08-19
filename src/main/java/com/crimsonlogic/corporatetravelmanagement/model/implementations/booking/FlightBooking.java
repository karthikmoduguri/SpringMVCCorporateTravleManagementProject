package com.crimsonlogic.corporatetravelmanagement.model.implementations.booking;

import com.crimsonlogic.corporatetravelmanagement.enums.BookingType;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;

import java.time.LocalDateTime;
import com.crimsonlogic.corporatetravelmanagement.enums.BookingStatus;

import org.springframework.format.annotation.DateTimeFormat;
public class FlightBooking extends Booking {

    private String airline;
    private String flightNumber;

    private String source;
    private String destination;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime departureTime;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime arrivalTime;

    private String travelClass;
    private String seatNumber;

    public FlightBooking() {
        super();
    }

    public FlightBooking(String bookingId,
                         String requestId,
                         String vendorId,
                         LocalDateTime bookingDate,
                         double bookingCost,
                         BookingStatus bookingStatus,
                         String airline,
                         String flightNumber,
                         String source,
                         String destination,
                         LocalDateTime departureTime,
                         LocalDateTime arrivalTime,
                         String travelClass,
                         String seatNumber) {

        super(
                bookingId,
                requestId,
                vendorId,
                bookingDate,
                bookingCost,
                BookingType.FLIGHT,
                bookingStatus
        );
        this.airline = airline;
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.travelClass = travelClass;
        this.seatNumber = seatNumber;
    }

    @Override
    public boolean book() {

        if(getBookingStatus()==BookingStatus.BOOKED) {
            return false;
        }

        setBookingStatus(BookingStatus.BOOKED);
        return true;
    }

    @Override
    public boolean cancel(String reason) {

        if(getBookingStatus()==BookingStatus.CANCELLED){
            return false;
        }

        setBookingStatus(BookingStatus.CANCELLED);;
        return true;
    }

    @Override
    public double calculateCost() {
        return getBookingCost();
    }

    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getTravelClass() {
        return travelClass;
    }

    public void setTravelClass(String travelClass) {
        this.travelClass = travelClass;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    @Override
    public String toString() {
        return "FlightBooking{" +
                "bookingId='" + getBookingId() + '\'' +
                ", requestId='" + getRequestId() + '\'' +
                ", vendorId='" + getVendorId() + '\'' +
                ", bookingDate=" + getBookingDate() +
                ", bookingCost=" + getBookingCost() +
                ", bookingStatus='" + getBookingStatus() + '\'' +
                ", airline='" + airline + '\'' +
                ", flightNumber='" + flightNumber + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", departureTime=" + departureTime +
                ", arrivalTime=" + arrivalTime +
                ", travelClass='" + travelClass + '\'' +
                ", seatNumber='" + seatNumber + '\'' +
                '}';
    }
}
