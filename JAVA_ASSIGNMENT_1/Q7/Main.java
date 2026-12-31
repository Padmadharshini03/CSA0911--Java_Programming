import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("input.txt"));
        Patient[] patients = new Patient[lines.size()];          // parent-type array
        for (int i = 0; i < patients.length; i++) {
            String[] f = lines.get(i).split(",");
            int age = Integer.parseInt(f[3]);
            patients[i] = switch (f[0]) {
                case "APPOINTMENT" -> new AppointmentPatient(f[1], f[2], age);
                case "EMERGENCY" -> new EmergencyPatient(f[1], f[2], age);
                default -> new Patient(f[1], f[2], age);
            };
        }
        for (Patient p : patients) {
            System.out.println(p.getName() + " | " + p.getClass().getSimpleName()
                    + " | priority " + p.calculatePriority()
                    + " | fee " + p.calculateFee(500)
                    + " | with lab " + p.calculateFee(500, 150));
        }
        Patient duplicate = new Patient("P001", "Ravi K", 45);
        System.out.println("equals: " + patients[0].equals(duplicate));
        System.out.println("same hashCode: " + (patients[0].hashCode() == duplicate.hashCode()));
        Set<Patient> register = new HashSet<>(Arrays.asList(patients));
        System.out.println("duplicate added: " + register.add(duplicate));
    }
}
