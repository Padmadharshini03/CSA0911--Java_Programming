package app;

import java.math.BigDecimal;
import java.util.function.Supplier;
import model.*;
import service.HealthCentre;

public class BaselineTests {
    static void check(String id, String type, String input, String expected, Supplier<Object> action) {
        String actual;
        try {
            actual = String.valueOf(action.get());
        } catch (RuntimeException e) {
            actual = e.getMessage();
        }
        System.out.println(id + "|" + type + "|" + input + "|" + expected + "|" + actual
                + "|" + (expected.equals(actual) ? "PASS" : "FAIL"));
    }

    static HealthCentre centre() {
        HealthCentre c = new HealthCentre();
        c.addDoctor(new Doctor("D01", "General", new BigDecimal("500.00"), 2));
        c.register(new Patient("P1", "Ravi", 45));
        c.register(new Patient("P2", "Lakshmi", 60));
        c.register(new Patient("P3", "Arun", 30));
        return c;
    }

    public static void main(String[] args) {
        check("T01", "Normal", "Book first slot", "0", () -> centre().book("P1", "D01"));
        check("T02", "Normal", "Bill for consultation", "500.00",
                () -> { HealthCentre c = centre();
                        return c.bill(c.checkIn("P1", "D01", Category.WALK_IN)).getAmount(); });
        check("T03", "Normal", "Emergency after walk-in", "P3",
                () -> { HealthCentre c = centre();
                        c.checkIn("P1", "D01", Category.WALK_IN);
                        c.checkIn("P3", "D01", Category.EMERGENCY);
                        return c.callNext().patient().getId(); });
        check("T04", "Boundary", "Age 60 before appointment", "P2",
                () -> { HealthCentre c = centre();
                        c.checkIn("P1", "D01", Category.APPOINTMENT);
                        c.checkIn("P2", "D01", Category.WALK_IN);
                        return c.callNext().patient().getId(); });
        check("T05", "Boundary", "Age 120", "120", () -> new Patient("P9", "A", 120).getAge());
        check("T06", "Boundary", "Third booking, 2 slots", "No slot available",
                () -> { HealthCentre c = centre();
                        c.book("P1", "D01");
                        c.book("P2", "D01");
                        return c.book("P3", "D01"); });
        check("T07", "Boundary", "Empty queue", "null", () -> centre().callNext());
        check("T08", "Invalid", "Age 121", "Invalid age", () -> new Patient("P9", "A", 121));
        check("T09", "Invalid", "Blank ID", "Blank patient ID", () -> new Patient(" ", "A", 20));
        check("T10", "Invalid", "Negative fee", "Negative fee",
                () -> new Doctor("D9", "General", new BigDecimal("-1"), 1));
        check("T11", "Invalid", "Duplicate ID", "Duplicate patient ID",
                () -> { centre().register(new Patient("P1", "B", 20)); return "accepted"; });
        check("T12", "Invalid", "Pay bill twice", "Already paid",
                () -> { HealthCentre c = centre();
                        Bill b = c.bill(c.checkIn("P1", "D01", Category.WALK_IN));
                        b.markPaid();
                        b.markPaid();
                        return "accepted"; });
    }
}
