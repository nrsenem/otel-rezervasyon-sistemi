package com.hotel.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public double calculate(double basePrice, LocalDate start, LocalDate end) {

        double price = basePrice;

        // Yaz sezonu
        if(start.getMonthValue() >= 6 && start.getMonthValue() <= 8){
            price *= 1.3;
        }

        // Hafta sonu
        if(start.getDayOfWeek() == DayOfWeek.SATURDAY ||
           start.getDayOfWeek() == DayOfWeek.SUNDAY){
            price *= 1.2;
        }

        long days = ChronoUnit.DAYS.between(start, end);

        return price * days;
    }
}
