public interface Payable {
    double amountDue();

    static String format(double amount) {
        return String.format("Rs.%.2f", amount);
    }
}
