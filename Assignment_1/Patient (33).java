public class Patient {
    protected final String id;
    protected final String name;
    protected final int age;

    public Patient(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID is blank");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age: " + age);
        this.id = id;
        this.name = name;
        this.age = age;
        System.out.println("  Patient constructor");
    }

    public boolean isSenior() { return age >= 60; }

    public int priority() { return isSenior() ? 2 : 4; }

    public String describe() { return id + " " + name + " (age " + age + ")"; }
}
