package model;

import java.math.BigDecimal;

public class Bill {
    private final Patient patient;
    private final BigDecimal amount;
    private boolean paid;

    public Bill(Patient patient, BigDecimal amount) {
        this.patient = patient;
        this.amount = amount;
    }

    public Patient getPatient()   { return patient; }
    public BigDecimal getAmount() { return amount; }
    public boolean isPaid()       { return paid; }

    public void markPaid() {
        if (paid) throw new IllegalStateException("Already paid");
        paid = true;
    }
}
