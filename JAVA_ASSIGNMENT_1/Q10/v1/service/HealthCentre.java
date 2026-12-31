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
        Patient p = patient(patientId);
        Doctor d = doctor(doctorId);
        for (int slot = 0; slot < d.getSlots(); slot++) {
            if (isTaken(p, d, slot)) continue;
            appointments.add(new Appointment(p, d, slot));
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
        Bill b = new Bill(t.patient(), t.doctor().getFee());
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
