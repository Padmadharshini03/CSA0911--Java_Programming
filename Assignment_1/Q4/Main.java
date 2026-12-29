import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) throws IOException {
        Doctor doctor = new Doctor("D01", "Dr. Meena", "Cardiology", new BigDecimal("500.00"));
        int token = 0;
        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            String[] f = line.split(",", -1);
            try {
                Patient p = new Patient(f[0], f[1], Integer.parseInt(f[2]));
                LocalDateTime time = LocalDateTime.of(2027, 1, 5, 9, 0).plusMinutes(15L * token);
                Appointment a = new Appointment(++token, p, doctor, time);
                Bill bill = new Bill(a);
                System.out.println(bill);
                bill.markPaid();
                System.out.println(bill);
            } catch (IllegalArgumentException e) {
                System.out.println("Rejected '" + line + "': " + e.getMessage());
            }
        }
    }
}
