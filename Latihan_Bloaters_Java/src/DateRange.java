import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record DateRange(LocalDate startDate, LocalDate endDate) {
    public DateRange {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Periode peminjaman wajib diisi.");
        }
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Periode peminjaman tidak valid.");
        }
    }

    public long durationInDays() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    public boolean overlaps(DateRange other) {
        return !startDate.isAfter(other.endDate) && !endDate.isBefore(other.startDate);
    }

    public String formatted() {
        return startDate + " s.d. " + endDate;
    }
}
