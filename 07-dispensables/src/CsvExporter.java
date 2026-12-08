import java.util.List;

public final class CsvExporter {
    String export(List<ReportRow> rows) {
        int totalCredit = ReportRow.totalCredit(rows);
        StringBuilder csv = new StringBuilder("Nama,Kategori,BeratKg,Kredit\n");
        for (ReportRow row : rows) {
            csv.append(escape(row.memberName())).append(',')
                    .append(escape(row.categoryName())).append(',')
                    .append(row.weightKg()).append(',')
                    .append(row.credit()).append('\n');
        }
        return csv.append("TOTAL,,,").append(totalCredit).toString();
    }

    private String escape(String field) {
        if (field.contains(",") || field.contains("\"")
                || field.contains("\n") || field.contains("\r")) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }
}
