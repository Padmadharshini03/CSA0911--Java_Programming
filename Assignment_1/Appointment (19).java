package model;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final int slot;
    private final Mode mode;

    public Appointment(Patient patient, Doctor doctor, int slot) {
        this(patient, doctor, slot, Mode.IN_PERSON);
    }

    public Appointment(Patient patient, Doctor doctor, int slot, Mode mode) {
        this.patient = patient;
        this.doctor = doctor;
        this.slot = slot;
        this.mode = mode;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor()   { return doctor; }
    public int getSlot()        { return slot; }
    public Mode getMode()       { return mode; }
}
