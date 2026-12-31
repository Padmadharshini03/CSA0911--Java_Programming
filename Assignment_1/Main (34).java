import java.io.IOException;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws IOException {
        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            String[] f = line.split(",");
            int age = Integer.parseInt(f[3]);
            System.out.println("Creating " + f[0]);
            Patient p = switch (f[0]) {
                case "WALKIN" -> new WalkInPatient(f[1], f[2], age, Integer.parseInt(f[4]));
                case "APPOINTMENT" -> new AppointmentPatient(f[1], f[2], age, f[4]);
                default -> new EmergencyPatient(f[1], f[2], age, f[4]);
            };
            System.out.println(p.describe() + " | priority " + p.priority());
        }
    }
}
