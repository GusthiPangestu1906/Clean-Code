import java.time.LocalDate;

public record ReportPeriod(LocalDate start, LocalDate end) {
    boolean contains(LocalDate date) {
        return !date.isBefore(start) && !date.isAfter(end);
    }

    String formatted() {
        return start + " s.d. " + end;
    }
}
