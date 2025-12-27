package com.examly.springapp.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @ManyToOne
    private Booking booking;

    private double amount;
    private LocalDate paymentDate;

    public Long getPaymentId() { 
        return paymentId; 
    }
    public void setPaymentId(Long paymentId) {
         this.paymentId = paymentId; 
        }
    public Booking getBooking() { 
        return booking; 
    }
    public void setBooking(Booking booking) { 
        this.booking = booking; 
    }
    public double getAmount() { 
        return amount; 
    }
    public void setAmount(double amount) { 
        this.amount = amount; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
}

