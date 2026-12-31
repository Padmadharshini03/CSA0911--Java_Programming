package service;

import java.math.BigDecimal;
import java.util.*;
import model.*;

public class HealthCentre {
    private final Map<String, Patient> patients = new HashMap<>();
    private final Map<String, Doctor> doctors = new HashMap<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final List<Bill> bills = new ArrayList<>();
    private final QueueManager queue = new QueueManager();
    private final FeePolicy feePolicy;

    public HealthCentre() {
        this(FeePolicy.standard());
    }

    public HealthCentre(FeePolicy feePolicy) {
        this.feePolicy = feePolicy;
    }

    public void addDoctor(Doctor d) { doctors.put(d.getId(), d); }

    public void register(Patient p) {
        if (patients.putIfAbsent(p.getId(), p) != null)
            throw new IllegalStateException("Duplicate patient ID");
    }

    private Patient patient(String id) {
        Patient p = patients.get(id);
        if (p == null) throw new IllegalArgumentException("Unknown patient");
        return p;
    }

    private Doctor doctor(String id) {
        Doctor d = doctors.get(id);
        if (d == null) throw new IllegalArgumentException("Unknown doctor");
        return d;
    }

    /** Books the first free slot; returns its number. */
    public int book(String patientId, String doctorId) {
        return book(patientId, doctorId, Mode.IN_PERSON);
    }

    public int book(String patientId, String doctorId, Mode mode) {
        Patient p = patient(patientId);
        Doctor d = doctor(doctorId);
        for (int slot = 0; slot < d.getSlots(); slot++) {
            if (isTaken(p, d, slot)) continue;
            appointments.add(new Appointment(p, d, slot, mode));
            return slot;
        }
        throw new IllegalStateException("No slot available");
    }

    private boolean isTaken(Patient p, Doctor d, int slot) {
        for (Appointment a : appointments)
            if (a.getSlot() == slot && (a.getDoctor() == d || a.getPatient() == p)) return true;
        return false;
    }

    public Token checkIn(String patientId, String doctorId, Category c) {
        return queue.add(patient(patientId), doctor(doctorId), c);
    }

    public Token callNext() { return queue.next(); }

    public Bill bill(Token t) {
        return createBill(t.patient(), t.doctor());
    }

    /** Tele-consultations are billed without a queue token. */
    public Bill billTele(String patientId, String doctorId) {
        for (Appointment a : appointments)
            if (a.getMode() == Mode.TELE && a.getPatient().getId().equals(patientId)
                    && a.getDoctor().getId().equals(doctorId))
                return createBill(a.getPatient(), a.getDoctor());
        throw new IllegalStateException("No tele appointment");
    }

    private Bill createBill(Patient p, Doctor d) {
        Bill b = new Bill(p, feePolicy.apply(p, d.getFee()));
        bills.add(b);
        return b;
    }

    public String dailySummary() {
        BigDecimal collected = BigDecimal.ZERO;
        for (Bill b : bills)
            if (b.isPaid()) collected = collected.add(b.getAmount());
        return "Patients=" + patients.size() + " Appointments=" + appointments.size()
                + " Bills=" + bills.size() + " Collected=Rs." + collected;
    }
}
