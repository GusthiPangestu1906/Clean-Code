import java.util.ArrayList;
import java.util.List;

public final class DepositLedger {
    private final List<Deposit> entries = new ArrayList<>();

    void add(Deposit deposit) {
        entries.add(deposit);
    }

    List<Deposit> entries() {
        return List.copyOf(entries);
    }
}
