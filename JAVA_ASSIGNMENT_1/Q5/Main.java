import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.file.*;

public class Main {
    static int sharedToken = 0;                  // shows the static-token problem

    public static void main(String[] args) throws IOException, InterruptedException {
        Branch chennai = new Branch("CHN");
        Branch tambaram = new Branch("TBM");
        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            String[] f = line.split(",");
            Branch b = f[0].equals("CHN") ? chennai : tambaram;
            System.out.println("static token " + (++sharedToken)
                    + " | branch token " + b.register(f[1]));
        }
        System.out.println("Registered patients (all branches): "
                + Branch.getRegisteredPatients());

        Object record = new Object();
        Object alias = record;                   // two references, one object
        WeakReference<Object> watch = new WeakReference<>(record);
        record = null;
        System.gc();
        System.out.println("alias still set, object alive: " + (watch.get() != null));
        alias = null;                            // now eligible for collection
        for (int i = 0; i < 10 && watch.get() != null; i++) {
            System.gc();
            Thread.sleep(50);
        }
        System.out.println("all references removed, collected: " + (watch.get() == null));
    }
}
