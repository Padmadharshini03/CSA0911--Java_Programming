import java.math.BigDecimal;

public class Doctor extends Person {
    private final String specialisation;
    private BigDecimal fee;

    public Doctor(String id, String name) {
        this(id, name, "General", new BigDecimal("300.00"));
    }

    public Doctor(String id, String name, String specialisation, BigDecimal fee) {
        super(id, name);
        if (specialisation == null || specialisation.isBlank())
            throw new IllegalArgumentException("Specialisation is blank");
        this.specialisation = specialisation;
        setFee(fee);
    }

    public final void setFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Invalid fee");
        this.fee = fee;
    }

    public String getSpecialisation() { return specialisation; }
    public BigDecimal getFee()        { return fee; }
}
