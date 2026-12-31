package model;

public class Doctor {
    private final String id;
    private double fee;

    public Doctor(String id, double fee) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Blank doctor ID");
        this.id = id;
        updateFee(fee);
    }

    public String getId()  { return id; }
    public double getFee() { return fee; }

    public void updateFee(double newFee) {
        if (!(newFee >= 0) || Double.isInfinite(newFee))
            throw new IllegalArgumentException("Invalid fee: " + newFee);
        fee = newFee;
    }
}
