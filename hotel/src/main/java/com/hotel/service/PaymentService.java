package com.hotel.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.hotel.entity.Payment;
import com.hotel.entity.Reservation;
import com.hotel.repository.PaymentRepository;
import com.hotel.repository.ReservationRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final ReservationRepository reservationRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          ReservationRepository reservationRepository) {
        this.paymentRepository = paymentRepository;
        this.reservationRepository = reservationRepository;
    }

    public Payment makePayment(Long reservationId, double amount, String method) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        Payment payment = new Payment();
        payment.setAmount(amount);
        payment.setMethod(method);
        payment.setStatus("PAID");
        payment.setPaymentDate(LocalDateTime.now());
        payment.setReservation(reservation);

        // Rezervasyon onaylanır
        reservation.setStatus("CONFIRMED");
        reservationRepository.save(reservation);

        return paymentRepository.save(payment);
    }
}
