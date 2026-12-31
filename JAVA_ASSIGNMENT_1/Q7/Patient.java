import java.util.Objects;

public class Patient {
    private final String id;
    private final String name;
    private final int age;

    public Patient(String id, String name, int age) {
        this.id = Objects.requireNonNull(id);
        this.name = name;
        this.age = age;
    }

    public final String getId() { return id; }       // cannot be overridden
    public String getName()     { return name; }
    public boolean isSenior()   { return age >= 60; }

    public int calculatePriority() { return isSenior() ? 2 : 4; }

    public double calculateFee(double base) { return base; }

    public double calculateFee(double base, double extra) {   // overloading
        return calculateFee(base) + extra;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patient)) return false;
        return id.equals(((Patient) o).id);
    }

    @Override
    public int hashCode() { return id.hashCode(); }
}
