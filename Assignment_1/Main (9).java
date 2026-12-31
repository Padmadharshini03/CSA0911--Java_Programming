package app;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.Map;
import model.*;
import service.AppointmentService;

public class Main {
    public static void main(String[] args) throws IOException {
        Map<String, Doctor> doctors = Map.of("D01", new Doctor("D01", 500),
                                             "D02", new Doctor("D02", 700));
        AppointmentService service = new AppointmentService();
        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            String[] f = line.split(",", -1);
            try {
                Patient p = new Patient(f[0], f[1], Integer.parseInt(f[2]));
                service.book(new Appointment(p, doctors.get(f[3]), LocalDateTime.parse(f[4])));
                System.out.println("BOOKED   " + p.getId() + " with " + f[3]);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("REJECTED '" + f[0] + "' " + f[3] + ": " + e.getMessage());
            }
        }
        try {
            doctors.get("D01").updateFee(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("REJECTED " + e.getMessage());
        }
        System.out.println("D01 fee still " + doctors.get("D01").getFee());
        try {
            service.getAppointments().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("REJECTED outside change to appointment list");
        }
        System.out.println("Appointments stored: " + service.getAppointments().size());
    }
}
