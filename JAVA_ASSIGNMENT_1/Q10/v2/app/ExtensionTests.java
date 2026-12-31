package app;

import static app.BaselineTests.check;

import java.math.BigDecimal;
import model.*;
import service.*;

public class ExtensionTests {
    static HealthCentre centre() {
        HealthCentre c = new HealthCentre(new SubsidisedFeePolicy());
        c.addDoctor(new Doctor("D01", "General", new BigDecimal("500.00"), 2));
        c.register(new Patient("P1", "Ravi", 45, true));
        c.register(new Patient("P2", "Lakshmi", 60));
        return c;
    }

    static Object teleBill(String id) {
        HealthCentre c = centre();
        c.book(id, "D01", Mode.TELE);
        return c.billTele(id, "D01").getAmount();
    }

    public static void main(String[] args) {
        check("T13", "Normal", "Tele bill, eligible", "250.00", () -> teleBill("P1"));
        check("T14", "Normal", "Tele bill, not eligible", "500.00", () -> teleBill("P2"));
        check("T15", "Normal", "In-person bill, eligible", "250.00",
                () -> { HealthCentre c = centre();
                        return c.bill(c.checkIn("P1", "D01", Category.WALK_IN)).getAmount(); });
        check("T16", "Boundary", "Tele uses a doctor slot", "1",
                () -> { HealthCentre c = centre();
                        c.book("P1", "D01", Mode.TELE);
                        return c.book("P2", "D01"); });
        check("T17", "Invalid", "Tele bill without booking", "No tele appointment",
                () -> centre().billTele("P1", "D01"));
    }
}
