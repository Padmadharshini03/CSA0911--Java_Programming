public class Patient extends Person {
    private final int age;
    private final boolean emergency;

    public Patient(String id, String name, int age) {
        this(id, name, age, false);          // constructor chaining
    }

    public Patient(String id, String name, int age, boolean emergency) {
        super(id, name);                     // initialise Person part first
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age: " + age);
        this.age = age;
        this.emergency = emergency;
    }

    public int getAge()          { return age; }
    public boolean isEmergency() { return emergency; }
    public boolean isSenior()    { return age >= 60; }
}
