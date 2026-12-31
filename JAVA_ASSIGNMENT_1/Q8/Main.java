import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        List<Patient> queue = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            String[] f = line.split(",");
            double fee = Double.parseDouble(f[3]);
            queue.add(f[0].equals("EMERGENCY")
                    ? new EmergencyPatient(f[1], f[2], fee)
                    : new WalkInPatient(f[1], f[2], fee));
        }
        queue.sort(Comparator.comparingInt(QueueEligible::priority));
        for (Patient p : queue) {
            System.out.println(p.category() + " | " + p.getName() + " | priority " + p.priority()
                    + " | " + Payable.format(p.amountDue()));
            System.out.println("  " + p.notifyMessage("Please proceed to the doctor"));
        }
    }
}
