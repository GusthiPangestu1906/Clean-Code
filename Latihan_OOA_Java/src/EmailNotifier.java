public final class EmailNotifier implements Notifier {
    @Override
    public String send(String recipient, String subject, String message) {
        return "Email ke " + recipient + " | " + subject + " | " + message;
    }
}
