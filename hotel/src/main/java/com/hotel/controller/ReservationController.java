package com.hotel.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.entity.Reservation;
import com.hotel.service.ReservationService;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // POST http://localhost:8080/reservations?roomId=1
    @PostMapping
    public Reservation createReservation(@RequestParam Long roomId,
                                         @RequestBody Reservation reservation) {
        return reservationService.createReservation(roomId, reservation);
    }
}
