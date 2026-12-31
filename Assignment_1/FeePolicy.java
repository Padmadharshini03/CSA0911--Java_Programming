package service;

import java.math.BigDecimal;
import model.Patient;

public interface FeePolicy {
    BigDecimal apply(Patient patient, BigDecimal baseFee);

    static FeePolicy standard() {
        return (patient, fee) -> fee;
    }
}
