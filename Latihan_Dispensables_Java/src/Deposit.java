import java.time.LocalDate;

public record Deposit(Member member, WasteCategory category, LocalDate date,
                      int weightKg, boolean verified, boolean cancelled) {
    int credit() {
        return weightKg * category.pricePerKg();
    }

    boolean isReportable() {
        return verified && !cancelled && weightKg > 0 && credit() > 0;
    }
}
