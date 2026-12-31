public class WalkInPatient extends Patient {
    public WalkInPatient(String name, String phone, double fee) { super(name, phone, fee); }

    @Override public String category() { return "Walk-in"; }
    @Override public int priority()    { return 4; }
    @Override public double amountDue() { return doctorFee; }
}
