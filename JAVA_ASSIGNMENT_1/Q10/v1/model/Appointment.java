package model;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final int slot;

    public Appointment(Patient patient, Doctor doctor, int slot) {
        this.patient = patient;
        this.doctor = doctor;
        this.slot = slot;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor()   { return doctor; }
    public int getSlot()        { return slot; }
}
