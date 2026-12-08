import java.util.List;

public record ReportRow(String memberName, String categoryName, int weightKg, int credit) {
    static ReportRow from(Deposit deposit) {
        return new ReportRow(deposit.member().name(), deposit.category().label(),
                deposit.weightKg(), deposit.credit());
    }

    static int totalCredit(List<ReportRow> rows) {
        int total = 0;
        for (ReportRow row : rows) {
            total += row.credit();
        }
        return total;
    }
}
