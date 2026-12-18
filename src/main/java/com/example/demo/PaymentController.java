package com.example.demo;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/payments")
    public List<Payment> getAllPayment() {
        return paymentService.getAllPayment();
    }

    @GetMapping("/payments/refNo/{refNo}")
    public ResponseEntity<Payment> getPaymentByRefNo(@PathVariable("refNo") String refNo) {
        Optional<Payment> foundPayment = paymentService.getPaymentByRefNo(refNo);
        if (foundPayment.isPresent()) {
            return ResponseEntity.ok(foundPayment.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/payments/task/{taskId}")
    public List<Payment> getPaymentsByTaskId(@PathVariable("taskId") UUID taskId) {
        return paymentService.getPaymentsByTaskId(taskId);
    }

    @PostMapping("/payments")
    public Payment addPayment(@RequestBody Payment payment) {
        return paymentService.addPayment(payment);
    }

    @PutMapping("/payments/{id}")
    public ResponseEntity<Payment> editPayment(@PathVariable("id") UUID id, @RequestBody Payment payment) {
        Optional<Payment> foundPayment = paymentService.editPayment(id, payment);
        if (foundPayment.isPresent()) {
            return ResponseEntity.ok(foundPayment.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/payments/{id}")
    public ResponseEntity<String> deletePayment(@PathVariable("id") UUID id) {
        Optional<Payment> deletedPayment = paymentService.deletePayment(id);
        if (deletedPayment.isPresent()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
