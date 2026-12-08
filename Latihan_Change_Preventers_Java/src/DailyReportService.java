import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class DailyReportService {
    private final PaymentLedger ledger;

    DailyReportService(PaymentLedger ledger) {
        this.ledger = ledger;
    }

    String buildDailyReport(LocalDate date) {
        String heading = formatReportHeading(date);
        return heading + "\n" + formatReportTotals();
    }

    private String formatReportHeading(LocalDate date) {
        String label = date.format(DateTimeFormatter.ofPattern("dd/MM/uuuu"));
        return "Rekap harian " + label;
    }

    private String formatReportTotals() {
        return "Jumlah pembayaran: " + ledger.count() + "\n"
                + "Total penerimaan: Rp" + ledger.total();
    }
}
