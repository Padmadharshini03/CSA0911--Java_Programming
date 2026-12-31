public class EmergencyPatient extends Patient {
    public EmergencyPatient(String name, String phone, double fee) { super(name, phone, fee); }

    @Override public String category() { return "Emergency"; }
    @Override public int priority()    { return 1; }
    @Override public double amountDue() { return doctorFee + 200; }
}
