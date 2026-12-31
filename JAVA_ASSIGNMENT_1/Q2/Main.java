import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class Main {
    enum PaymentStatus { PENDING, PAID, WAIVED }

    static void validate(String line) {
        String[] f = line.split(",", -1);
        try {
            if (f[0].isBlank()) throw new IllegalArgumentException("blank patient ID");
            int age = Integer.parseInt(f[1]);              // String to int
            if (age < 0 || age > 120) throw new IllegalArgumentException("age out of range");
            LocalDateTime when = LocalDateTime.parse(f[2]); // String to date-time
            BigDecimal fee = new BigDecimal(f[3]);          // String to decimal
            if (fee.signum() < 0) throw new IllegalArgumentException("negative fee");
            System.out.println("VALID   " + f[0] + " age=" + age + " at=" + when
                    + " fee=" + fee + " status=" + PaymentStatus.PENDING);
        } catch (NumberFormatException e) {
            System.out.println("INVALID " + line + " -> not a number");
        } catch (DateTimeParseException e) {
            System.out.println("INVALID " + line + " -> bad date or time");
        } catch (IllegalArgumentException e) {
            System.out.println("INVALID " + line + " -> " + e.getMessage());
        }
    }

    public static void main(String[] args) throws IOException {
        for (String line : Files.readAllLines(Path.of("input.txt"))) validate(line);

        String[] doctors = {"Dr. Meena (General)", "Dr. Suresh (Cardiology)"};
        String[][] slots = {                      // jagged: 3 slots and 2 slots
            {"09:00", "09:15", "09:30"},
            {"10:00", "10:30"}
        };
        String[][] booked = new String[doctors.length][];
        for (int d = 0; d < doctors.length; d++) booked[d] = new String[slots[d].length];
        booked[0][0] = "P001";
        booked[1][1] = "P002";

        int[][] waiting = new int[doctors.length][10]; // token numbers per doctor
        int[] count = new int[doctors.length];
        waiting[0][count[0]++] = 1;
        waiting[1][count[1]++] = 2;

        for (int d = 0; d < doctors.length; d++) {
            System.out.println(doctors[d]);
            for (int s = 0; s < slots[d].length; s++)
                System.out.println("  " + slots[d][s] + " : "
                        + (booked[d][s] == null ? "FREE" : booked[d][s]));
            System.out.print("  Waiting tokens:");
            for (int i = 0; i < count[d]; i++) System.out.print(" " + waiting[d][i]);
            System.out.println();
        }

        System.out.println("double 0.1 + 0.2     = " + (0.1 + 0.2));
        System.out.println("BigDecimal 0.1 + 0.2 = "
                + new BigDecimal("0.1").add(new BigDecimal("0.2")));
        int last = Integer.MAX_VALUE;
        System.out.println("MAX_VALUE + 1        = " + (last + 1));
        try {
            Math.incrementExact(last);
        } catch (ArithmeticException e) {
            System.out.println("incrementExact       : " + e.getMessage());
        }
    }
}
