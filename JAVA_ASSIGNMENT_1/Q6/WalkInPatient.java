public class WalkInPatient extends Patient {
    private final int arrivalOrder;

    public WalkInPatient(String id, String name, int age, int arrivalOrder) {
        super(id, name, age);
        this.arrivalOrder = arrivalOrder;
        System.out.println("  WalkInPatient constructor");
    }

    @Override
    public String describe() { return super.describe() + " walk-in, arrival " + arrivalOrder; }
}
