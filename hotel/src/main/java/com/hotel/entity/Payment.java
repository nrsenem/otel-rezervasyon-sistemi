package com.hotel.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;          // Ödenen para
    private String method;          // CREDIT_CARD, CASH, TRANSFER
    private String status;          // PAID, FAILED
    private LocalDateTime paymentDate;

    @OneToOne
    private Reservation reservation;

    // ---------- GETTERS ----------
    public Long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getMethod() {
        return method;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public Reservation getReservation() {
        return reservation;
    }

    // ---------- SETTERS ----------
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
}
