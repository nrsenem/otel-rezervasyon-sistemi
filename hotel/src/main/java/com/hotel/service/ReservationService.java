package com.hotel.service;

import org.springframework.stereotype.Service;

import com.hotel.entity.Reservation;
import com.hotel.entity.Room;
import com.hotel.repository.ReservationRepository;
import com.hotel.repository.RoomRepository;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final PricingService pricingService;

    public ReservationService(
            ReservationRepository reservationRepository,
            RoomRepository roomRepository,
            PricingService pricingService
    ) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
        this.pricingService = pricingService;
    }

    public Reservation createReservation(Long roomId, Reservation reservation) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        double total = pricingService.calculate(
                room.getPricePerNight(),
                reservation.getCheckIn(),
                reservation.getCheckOut()
        );

        reservation.setRoom(room);
        reservation.setTotalPrice(total);
        reservation.setStatus("PENDING");

        return reservationRepository.save(reservation);
    }
}
