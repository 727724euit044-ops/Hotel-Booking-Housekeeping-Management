package com.examly.springapp.service;

import com.examly.springapp.model.Payment;

import java.util.List;
import java.util.Optional;

public interface PaymentService {
    Payment addPayment(Payment payment);
    Payment updatePayment(Long id, Payment payment);
    Optional<Payment> getPaymentById(Long id);
    List<Payment> getAllPayments();
    void deletePayment(Long id);
}

