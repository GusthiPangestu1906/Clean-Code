import java.util.ArrayList;
import java.util.List;

public final class NotificationService {
    private final List<String> outbox = new ArrayList<>();

    void recordApproval(LoanRequest request) {
        outbox.add(request.student().email() + " | Pengajuan #" + request.id()
                + " disetujui untuk " + request.equipment().name()
                + " (" + request.period().formatted() + ")");
    }

    List<String> outbox() {
        return List.copyOf(outbox);
    }
}
