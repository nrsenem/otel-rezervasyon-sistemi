package com.hotel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;
    private String type;
    private int capacity;
    private double pricePerNight;
    private boolean available = true;
    
    public double getPricePerNight() {
    return pricePerNight;
}
 public Long getId() {
        return id;
    }

}
