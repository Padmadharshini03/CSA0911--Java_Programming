import java.time.LocalDateTime;

public class Appointment {
    private final int token;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime time;

    public Appointment(int token, Patient patient, Doctor doctor, LocalDateTime time) {
        if (token <= 0) throw new IllegalArgumentException("Token must be positive");
        if (patient == null || doctor == null || time == null)
            throw new IllegalArgumentException("Patient, doctor and time are required");
        this.token = token;
        this.patient = patient;
        this.doctor = doctor;
        this.time = time;
    }

    public int getToken()          { return token; }
    public Patient getPatient()    { return patient; }
    public Doctor getDoctor()      { return doctor; }
    public LocalDateTime getTime() { return time; }
}
