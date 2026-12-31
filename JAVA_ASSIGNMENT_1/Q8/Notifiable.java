public interface Notifiable {
    String contact();

    default String notifyMessage(String text) {
        return "SMS to " + contact() + ": " + text;
    }
}
