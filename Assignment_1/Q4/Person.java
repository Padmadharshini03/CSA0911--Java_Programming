public class Person {
    private final String id;
    private final String name;

    public Person(String id, String name) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID is blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is blank");
        this.id = id;
        this.name = name;
    }

    public String getId()   { return id; }
    public String getName() { return name; }
}
