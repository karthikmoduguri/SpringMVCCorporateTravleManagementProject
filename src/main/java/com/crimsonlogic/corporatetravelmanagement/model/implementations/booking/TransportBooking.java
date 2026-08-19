package com.crimsonlogic.corporatetravelmanagement.model.implementations.booking;

import com.crimsonlogic.corporatetravelmanagement.enums.BookingStatus;
import com.crimsonlogic.corporatetravelmanagement.enums.BookingType;
import com.crimsonlogic.corporatetravelmanagement.model.abstraction.Booking;

import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
public class TransportBooking extends Booking {

    private String transportType;
    private String providerName;

    private String pickupLocation;
    private String dropLocation;

    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime pickupTime;

    private String vehicleNumber;

    private double distance;
    private double costPerKm;

    public TransportBooking() {
        super();
    }

    public TransportBooking(String bookingId,
                            String requestId,
                            String vendorId,
                            LocalDateTime bookingDate,
                            double bookingCost,
                            BookingStatus bookingStatus,
                            String transportType,
                            String providerName,
                            String pickupLocation,
                            String dropLocation,
                            LocalDateTime pickupTime,
                            String vehicleNumber,
                            double distance,
                            double costPerKm) {

        super(
                bookingId,
                requestId,
                vendorId,
                bookingDate,
                bookingCost,
                BookingType.TRANSPORT,
                bookingStatus
        );

        this.transportType = transportType;
        this.providerName = providerName;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.pickupTime = pickupTime;
        this.vehicleNumber = vehicleNumber;
        this.distance = distance;
        this.costPerKm = costPerKm;
    }

    @Override
    public boolean book() {

        if (getBookingStatus()==BookingStatus.BOOKED) {
            return false;
        }

        setBookingCost(calculateCost());
        setBookingStatus(BookingStatus.BOOKED);

        return true;
    }

    @Override
    public boolean cancel(String reason) {

        if (getBookingStatus()==BookingStatus.CANCELLED) {
            return false;
        }

        setBookingStatus(BookingStatus.CANCELLED);

        return true;
    }

    @Override
    public double calculateCost() {
        return distance * costPerKm;
    }

    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(String dropLocation) {
        this.dropLocation = dropLocation;
    }

    public LocalDateTime getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(LocalDateTime pickupTime) {
        this.pickupTime = pickupTime;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getCostPerKm() {
        return costPerKm;
    }

    public void setCostPerKm(double costPerKm) {
        this.costPerKm = costPerKm;
    }

    @Override
    public String toString() {
        return "TransportBooking{" +
                "bookingId='" + getBookingId() + '\'' +
                ", requestId='" + getRequestId() + '\'' +
                ", vendorId='" + getVendorId() + '\'' +
                ", bookingDate=" + getBookingDate() +
                ", bookingCost=" + getBookingCost() +
                ", bookingStatus='" + getBookingStatus() + '\'' +
                ", transportType='" + transportType + '\'' +
                ", providerName='" + providerName + '\'' +
                ", pickupLocation='" + pickupLocation + '\'' +
                ", dropLocation='" + dropLocation + '\'' +
                ", pickupTime=" + pickupTime +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", distance=" + distance +
                ", costPerKm=" + costPerKm +
                '}';
    }
}
