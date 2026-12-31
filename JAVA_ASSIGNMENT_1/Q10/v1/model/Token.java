package model;

public record Token(int number, Patient patient, Doctor doctor, Category category) {
    public int priority() {
        if (category == Category.EMERGENCY) return 1;
        if (patient.isSenior()) return 2;
        return category == Category.APPOINTMENT ? 3 : 4;
    }
}
