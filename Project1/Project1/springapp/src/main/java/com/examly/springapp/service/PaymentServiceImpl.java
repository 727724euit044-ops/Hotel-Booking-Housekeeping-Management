package com.examly.springapp.service;

import com.examly.springapp.model.Payment;
import com.examly.springapp.repository.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepo repo;

    @Override
    public Payment addPayment(Payment payment) {
        return repo.save(payment);
    }

    @Override
    public Payment updatePayment(Long id, Payment payment) {
        payment.setPaymentId(id);
        return repo.save(payment);
    }

    @Override
    public Optional<Payment> getPaymentById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<Payment> getAllPayments() {
        return repo.findAll();
    }

    @Override
    public void deletePayment(Long id) {
        repo.deleteById(id);
    }
}

