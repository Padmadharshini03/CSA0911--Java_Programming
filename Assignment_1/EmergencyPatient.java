public class EmergencyPatient extends Patient {
    public EmergencyPatient(String id, String name, int age) { super(id, name, age); }

    @Override
    public int calculatePriority() { return 1; }

    @Override
    public double calculateFee(double base) { return base + 200; }
}
