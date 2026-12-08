import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LoanRequestRepository {
    private final Map<Integer, LoanRequest> requests = new LinkedHashMap<>();
    private int nextId = 1;

    int nextId() {
        return nextId++;
    }

    void save(LoanRequest request) {
        requests.put(request.id(), request);
    }

    LoanRequest find(int id) {
        LoanRequest request = requests.get(id);
        if (request == null) {
            throw new IllegalArgumentException("Pengajuan tidak ditemukan.");
        }
        return request;
    }

    List<LoanRequest> all() {
        return List.copyOf(requests.values());
    }
}
