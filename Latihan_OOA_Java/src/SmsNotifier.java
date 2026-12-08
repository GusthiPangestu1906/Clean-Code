public final class SmsNotifier implements Notifier {
    @Override
    public String send(String recipient, String subject, String message) {
        return "SMS ke " + recipient + " | " + subject + " | " + message;
    }
}
