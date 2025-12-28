package com.hotel.controller.dto;

import java.time.LocalDate;

public class ReservationRequest {

    public Long roomId;
    public String customerName;
    public String customerEmail;
    public String customerPhone;
    public LocalDate checkIn;
    public LocalDate checkOut;
}
