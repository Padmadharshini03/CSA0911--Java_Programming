public abstract class Patient implements QueueEligible, Notifiable, Payable {
    private final String name;
    private final String phone;
    protected final double doctorFee;

    protected Patient(String name, String phone, double doctorFee) {
        this.name = name;
        this.phone = phone;
        this.doctorFee = doctorFee;
    }

    public String getName() { return name; }

    @Override
    public String contact() { return phone; }

    public abstract String category();
}
