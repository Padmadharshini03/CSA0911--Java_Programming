package model;

import java.time.LocalDateTime;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime time;

    public Appointment(Patient patient, Doctor doctor, LocalDateTime time) {
        if (patient == null || doctor == null || time == null)
            throw new IllegalArgumentException("Missing appointment data");
        this.patient = patient;
        this.doctor = doctor;
        this.time = time;
    }

    public Patient getPatient()    { return patient; }
    public Doctor getDoctor()      { return doctor; }
    public LocalDateTime getTime() { return time; }

    public boolean conflictsWith(Appointment other) {
        return time.equals(other.time)
                && (doctor.getId().equals(other.doctor.getId())
                    || patient.getId().equals(other.patient.getId()));
    }
}
