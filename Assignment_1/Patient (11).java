package model;

public class Patient {
    private final String id;
    private final String name;
    private final int age;

    public Patient(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Blank patient ID");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Blank name");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId()     { return id; }
    public String getName()   { return name; }
    public int getAge()       { return age; }
    public boolean isSenior() { return age >= 60; }
}
