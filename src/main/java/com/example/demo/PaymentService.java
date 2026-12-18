package com.example.demo;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public List<Payment> getAllPayment() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentByRefNo(String refNo) {
        return paymentRepository.findByRefNo(refNo);
    }

    public List<Payment> getPaymentsByTaskId(UUID id) {
        return paymentRepository.findByTaskId(id);
    }

    public Payment addPayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    public Optional<Payment> editPayment(UUID id, Payment payment) {
        Optional<Payment> foundPayment = paymentRepository.findById(id);
        if (foundPayment.isPresent()) {
            Payment actualPayment = foundPayment.get();
            actualPayment.setStatus(payment.getStatus());
            actualPayment.setDateScheduled(payment.getDateScheduled());
            actualPayment.setDatePaid(payment.getDatePaid());
            actualPayment.setDateCancelled(payment.getDateCancelled());
            Payment updated = paymentRepository.save(actualPayment);
            return Optional.of(updated);
        }
        return foundPayment;
    }

    public Optional<Payment> deletePayment(UUID id) {
        Optional<Payment> foundPayment = paymentRepository.findById(id);
        if (foundPayment.isPresent()) {
            paymentRepository.deleteById(id);
        }
        return foundPayment;
    }
}
