import java.util.List;

public final class ReportService {
    private final DepositLedger ledger;

    ReportService(DepositLedger ledger) {
        this.ledger = ledger;
    }

    int countInPeriod(ReportPeriod period) {
        int count = 0;
        for (Deposit deposit : ledger.entries()) {
            if (period.contains(deposit.date())) {
                count++;
            }
        }
        return count;
    }

    List<ReportRow> reportRows(ReportPeriod period) {
        return ledger.entries().stream()
                .filter(deposit -> period.contains(deposit.date()) && deposit.isReportable())
                .map(ReportRow::from)
                .toList();
    }

    String dashboard(ReportPeriod period, List<ReportRow> rows) {
        int totalCredit = ReportRow.totalCredit(rows);
        return "Laporan setoran " + period.formatted()
                + "\nSetoran tercatat: " + countInPeriod(period)
                + "\nSetoran masuk laporan: " + rows.size()
                + "\nTotal kredit: Rp" + totalCredit;
    }
}
