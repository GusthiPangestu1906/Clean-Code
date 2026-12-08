import java.util.ArrayList;
import java.util.List;

public final class PaymentLedger {
    private final List<Integer> payments = new ArrayList<>();

    int recordPayment(Workshop workshop, Attendee attendee) {
        int chargedFee = workshop.calculateFee(attendee);
        payments.add(chargedFee);
        return chargedFee;
    }

    int count() {
        return payments.size();
    }

    int total() {
        return payments.stream().mapToInt(Integer::intValue).sum();
    }
}
