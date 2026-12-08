public interface Notifier {
    String send(String recipient, String subject, String message);
}
