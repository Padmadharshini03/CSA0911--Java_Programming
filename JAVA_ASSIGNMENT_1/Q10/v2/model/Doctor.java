package model;

import java.math.BigDecimal;

public class Doctor {
    private final String id;
    private final String specialisation;
    private final BigDecimal fee;
    private final int slots;

    public Doctor(String id, String specialisation, BigDecimal fee, int slots) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Blank doctor ID");
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Negative fee");
        if (slots < 0) throw new IllegalArgumentException("Negative slot count");
        this.id = id;
        this.specialisation = specialisation;
        this.fee = fee;
        this.slots = slots;
    }

    public String getId()             { return id; }
    public String getSpecialisation() { return specialisation; }
    public BigDecimal getFee()        { return fee; }
    public int getSlots()             { return slots; }
}
