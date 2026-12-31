package service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import model.Patient;

public class SubsidisedFeePolicy implements FeePolicy {
    private static final BigDecimal RATE = new BigDecimal("0.50");

    @Override
    public BigDecimal apply(Patient patient, BigDecimal fee) {
        if (!patient.isSubsidyEligible()) return fee;
        return fee.multiply(RATE).setScale(2, RoundingMode.HALF_UP);
    }
}
