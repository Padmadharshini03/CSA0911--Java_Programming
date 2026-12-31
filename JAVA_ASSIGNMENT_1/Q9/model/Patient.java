package model;

public class Patient {
    private final String id;
    private String name;
    private int age;

    public Patient(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Blank patient ID");
        this.id = id;
        setName(name);
        setAge(age);
    }

    public String getId()   { return id; }
    public String getName() { return name; }
    public int getAge()     { return age; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Blank name");
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age: " + age);
        this.age = age;
    }
}
