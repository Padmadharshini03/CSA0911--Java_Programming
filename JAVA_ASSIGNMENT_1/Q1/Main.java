import java.io.IOException;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws IOException {
        int token = 0;
        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            String[] f = line.split(",");
            int age = Integer.parseInt(f[2]);
            String priority = f[3].equals("EMERGENCY") ? "EMERGENCY"
                    : age >= 60 ? "SENIOR" : "NORMAL";
            token++;
            System.out.println("Token " + token + " | " + f[0] + " | " + f[1]
                    + " | " + f[3] + " | priority " + priority);
        }
    }
}
