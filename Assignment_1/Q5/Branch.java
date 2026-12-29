public class Branch {
    private static int registeredPatients = 0;   // one copy for the whole program

    private final String code;                   // one copy per branch
    private int lastToken = 0;

    public Branch(String code) {
        this.code = code;
    }

    public synchronized String register(String name) {
        lastToken = Math.incrementExact(lastToken);
        countPatient();
        return code + "-" + String.format("%03d", lastToken) + " " + name;
    }

    private static synchronized void countPatient() {
        registeredPatients++;
    }

    public static synchronized int getRegisteredPatients() {
        return registeredPatients;
    }
}
