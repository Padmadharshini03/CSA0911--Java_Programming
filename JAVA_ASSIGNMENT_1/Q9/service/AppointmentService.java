package service;

import java.util.ArrayList;
import java.util.List;
import model.Appointment;

public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<>();

    public void book(Appointment request) {
        for (Appointment existing : appointments)
            if (existing.conflictsWith(request))
                throw new IllegalStateException("Conflicting appointment");
        appointments.add(request);
    }

    public List<Appointment> getAppointments() {
        return List.copyOf(appointments);          // read-only copy
    }
}
