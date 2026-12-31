import java.math.BigDecimal;

public class Bill {
    private final Appointment appointment;
    private final BigDecimal amount;
    private boolean paid;

    public Bill(Appointment appointment) {
        this(appointment, BigDecimal.ZERO);
    }

    public Bill(Appointment appointment, BigDecimal extraCharge) {
        if (appointment == null) throw new IllegalArgumentException("Appointment required");
        if (extraCharge == null || extraCharge.signum() < 0)
            throw new IllegalArgumentException("Invalid extra charge");
        this.appointment = appointment;
        this.amount = appointment.getDoctor().getFee().add(extraCharge);
    }

    public void markPaid() {
        if (paid) throw new IllegalStateException("Bill already paid");
        paid = true;
    }

    public BigDecimal getAmount() { return amount; }

    @Override
    public String toString() {
        return "Token " + appointment.getToken() + " | " + appointment.getPatient().getName()
                + " | " + appointment.getDoctor().getName() + " | Rs." + amount
                + (paid ? " | PAID" : " | PENDING");
    }
}
