import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class Main {
    static int[] allocateSlot(String[][] booked, int doctor, String patientId) {
        if (patientId == null || patientId.isBlank()) return null;
        if (doctor < 0 || doctor >= booked.length) return null;
        for (int d = 0; d < booked.length; d++)        // patient already booked?
            for (String id : booked[d])
                if (patientId.equals(id)) return null;
        for (int s = 0; s < booked[doctor].length; s++) {
            if (booked[doctor][s] != null) continue;   // occupied, try next
            booked[doctor][s] = patientId;
            return new int[] {doctor, s};
        }
        return null;                                   // no slot available
    }

    static int rank(String category) {
        switch (category) {
            case "EMERGENCY":   return 1;
            case "SENIOR":      return 2;
            case "APPOINTMENT": return 3;
            default:            return 4;
        }
    }

    static int selectNext(int[] token, String[] category, boolean[] served, int size) {
        int best = -1;
        for (int i = 0; i < size; i++) {
            if (served[i]) continue;
            if (best == -1 || rank(category[i]) < rank(category[best])
                    || (rank(category[i]) == rank(category[best]) && token[i] < token[best]))
                best = i;
            if (rank(category[best]) == 1) break; // tokens are in ascending order
        }
        return best;                                   // -1 means queue empty
    }

    public static void main(String[] args) throws IOException {
        String[][] booked = {new String[2], new String[1]};
        String[] requests = {"P001", "P002", "P003", "P001", ""};
        for (String id : requests) {
            int[] r = allocateSlot(booked, 0, id);
            System.out.println("Request '" + id + "' -> "
                    + (r == null ? "NOT ALLOCATED" : "doctor 0, slot " + r[1]));
        }
        System.out.println("Invalid doctor 5 -> "
                + (allocateSlot(booked, 5, "P009") == null ? "NOT ALLOCATED" : "ALLOCATED"));

        List<String> lines = Files.readAllLines(Path.of("input.txt"));
        int n = lines.size();
        int[] token = new int[n];
        String[] category = new String[n];
        boolean[] served = new boolean[n];
        for (int i = 0; i < n; i++) {
            String[] f = lines.get(i).split(",");
            token[i] = Integer.parseInt(f[0]);
            category[i] = f[1];
            served[i] = Boolean.parseBoolean(f[2]);
        }
        int next;
        while ((next = selectNext(token, category, served, n)) != -1) {
            System.out.println("Call token " + token[next] + " (" + category[next] + ")");
            served[next] = true;
        }
        System.out.println("Queue empty");
    }
}
