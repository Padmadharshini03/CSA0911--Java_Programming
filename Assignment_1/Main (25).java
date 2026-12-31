package app;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import model.*;
import service.HealthCentre;
import service.SubsidisedFeePolicy;

public class Main {
    public static void main(String[] args) throws IOException {
        HealthCentre centre = new HealthCentre(new SubsidisedFeePolicy());
        centre.addDoctor(new Doctor("D01", "General", new BigDecimal("500.00"), 3));
        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            String[] f = line.split(",");
            centre.register(new Patient(f[0], f[1], Integer.parseInt(f[2])));
            Category c = Category.valueOf(f[3]);
            if (c == Category.APPOINTMENT) centre.book(f[0], "D01");
            centre.checkIn(f[0], "D01", c);
        }
        Token t;
        while ((t = centre.callNext()) != null) {
            Bill b = centre.bill(t);
            b.markPaid();
            System.out.println("Token " + t.number() + " " + t.patient().getName()
                    + " priority " + t.priority() + " paid Rs." + b.getAmount());
        }
        centre.register(new Patient("P005", "Mohan Das", 50, true));
        centre.book("P005", "D01", Mode.TELE);
        Bill tele = centre.billTele("P005", "D01");
        tele.markPaid();
        System.out.println("Tele-consultation Mohan Das paid Rs." + tele.getAmount());
        System.out.println(centre.dailySummary());
    }
}
