package model;

public class Patient {
    private final String id;
    private final String name;
    private final int age;
    private final boolean subsidyEligible;

    public Patient(String id, String name, int age) {
        this(id, name, age, false);
    }

    public Patient(String id, String name, int age, boolean subsidyEligible) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Blank patient ID");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Blank name");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
        this.id = id;
        this.name = name;
        this.age = age;
        this.subsidyEligible = subsidyEligible;
    }

    public String getId()     { return id; }
    public String getName()   { return name; }
    public int getAge()       { return age; }
    public boolean isSubsidyEligible() { return subsidyEligible; }
    public boolean isSenior() { return age >= 60; }
}
