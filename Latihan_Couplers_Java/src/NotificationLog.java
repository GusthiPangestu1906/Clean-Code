import java.util.ArrayList;
import java.util.List;

public final class NotificationLog {
    private final List<String> messages = new ArrayList<>();

    void record(String message) {
        messages.add(message);
    }

    List<String> messages() {
        return List.copyOf(messages);
    }
}
