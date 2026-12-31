public class AppointmentPatient extends Patient {
    private final String slot;

    public AppointmentPatient(String id, String name, int age, String slot) {
        super(id, name, age);
        this.slot = slot;
        System.out.println("  AppointmentPatient constructor");
    }

    @Override
    public int priority() { return isSenior() ? 2 : 3; }

    @Override
    public String describe() { return super.describe() + " appointment at " + slot; }
}
