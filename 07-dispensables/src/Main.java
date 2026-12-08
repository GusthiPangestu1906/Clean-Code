import java.time.LocalDate;
import java.util.List;

public final class Main {
    public static void main(String[] args) {
        Member nisa = new Member("M-01", "Nisa");
        Member bayu = new Member("M-02", "Bayu");
        WasteCategory plastic = new WasteCategory("Plastik", 2_000);
        WasteCategory paper = new WasteCategory("Kertas", 1_000);
        DepositLedger ledger = new DepositLedger();

        ledger.add(new Deposit(nisa, plastic, LocalDate.of(2026, 11, 1), 3, true, false));
        ledger.add(new Deposit(bayu, paper, LocalDate.of(2026, 11, 30), 4, true, false));
        ledger.add(new Deposit(bayu, plastic, LocalDate.of(2026, 11, 10), 2, false, false));
        ledger.add(new Deposit(nisa, paper, LocalDate.of(2026, 11, 15), 5, true, true));
        ledger.add(new Deposit(nisa, paper, LocalDate.of(2026, 11, 20), 0, true, false));
        ledger.add(new Deposit(nisa, plastic, LocalDate.of(2026, 10, 31), 2, true, false));
        ledger.add(new Deposit(bayu, paper, LocalDate.of(2026, 12, 1), 2, true, false));

        ReportPeriod period = new ReportPeriod(LocalDate.of(2026, 11, 1),
                LocalDate.of(2026, 11, 30));
        ReportService reports = new ReportService(ledger);
        List<ReportRow> rows = reports.reportRows(period);
        System.out.println(reports.dashboard(period, rows));
        System.out.println();
        System.out.println(new CsvExporter().export(rows));
    }
}
