import java.time.LocalDate;

public final class Main {
    public static void main(String[] args) {
        PricePreview preview = new PricePreview();
        PaymentLedger ledger = new PaymentLedger();
        RegistrationDesk desk = new RegistrationDesk(ledger);
        DailyReportService reportService = new DailyReportService(ledger);
        Workshop coding = new Workshop("Coding Dasar", 100_000, "COD", "Lab A");
        Workshop design = new Workshop("Desain Poster", 80_000, "DSN", "Studio B");

        process(preview, desk, coding, new Attendee("Rani", true, 19));
        process(preview, desk, design, new Attendee("Bima", false, 20));
        process(preview, desk, coding, new Attendee("Dita", true, 15));

        System.out.println(reportService.buildDailyReport(LocalDate.of(2026, 11, 23)));
    }

    private static void process(PricePreview preview, RegistrationDesk desk,
                                Workshop workshop, Attendee attendee) {
        System.out.println(preview.quote(workshop, attendee));
        try {
            AdmissionPass pass = desk.register(workshop, attendee);
            System.out.println(pass);
        } catch (IllegalArgumentException error) {
            System.out.println("Pendaftaran " + attendee.name() + " ditolak | "
                    + error.getMessage());
        }
    }
}
