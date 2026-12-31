public class EmergencyPatient extends Patient {
    private final String reason;

    public EmergencyPatient(String id, String name, int age, String reason) {
        super(id, name, age);
        this.reason = reason;
        System.out.println("  EmergencyPatient constructor");
    }

    @Override
    public int priority() { return 1; }

    @Override
    public String describe() { return super.describe() + " EMERGENCY: " + reason; }
}
