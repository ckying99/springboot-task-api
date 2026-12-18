package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String refNo;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private LocalDate dateScheduled;
    private LocalDate datePaid;
    private LocalDate dateCancelled;

    @ManyToOne
    private Task task;

    public Payment(String refNo, PaymentStatus status,
        LocalDate dateScheduled, LocalDate datePaid,
        LocalDate dateCancelled, Task task) {
        this.refNo = refNo;
        this.status = status;
        this.dateScheduled = dateScheduled;
        this.datePaid = datePaid;
        this.dateCancelled = dateCancelled;
        this.task = task;
    }

    public Payment() {
        super();
    }

    // Getter
    public UUID getId() {
        return this.id;
    }

    public String getRefNo() {
        return this.refNo;
    }

    public Task getTask() {
        return this.task;
    }

    public PaymentStatus getStatus() {
        return this.status;
    }

    public LocalDate getDateScheduled() {
        return this.dateScheduled;
    }

    public LocalDate getDatePaid() {
        return this.datePaid;
    }

    public LocalDate getDateCancelled() {
        return this.dateCancelled;
    }

    // Setter
    public void setId(UUID id) {
        this.id = id;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public void setDateScheduled(LocalDate dateScheduled) {
        this.dateScheduled = dateScheduled;
    }

    public void setDatePaid(LocalDate datePaid) {
        this.datePaid = datePaid;
    }

    public void setDateCancelled(LocalDate dateCancelled) {
        this.dateCancelled = dateCancelled;
    }
}
