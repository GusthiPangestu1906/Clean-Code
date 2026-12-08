import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public final class Main {
    public static void main(String[] args) {
        Equipment camera = new Equipment("CAM-01", "Kamera");
        Inventory inventory = new Inventory(List.of(camera));
        LoanRequestRepository repository = new LoanRequestRepository();
        NotificationService notifications = new NotificationService();
        LoanRequestService service = new LoanRequestService(inventory, repository, notifications);
        LoanRequestController controller = new LoanRequestController(service);

        Student nisa = new Student("M001", "Nisa", "nisa@example.com");
        Student bayu = new Student("M002", "Bayu", "bayu@example.com");
        LocalDate submittedOn = LocalDate.of(2026, 11, 23);
        DateRange loanPeriod = new DateRange(LocalDate.of(2026, 11, 26), LocalDate.of(2026, 11, 27));

        int firstId = controller.submit(new LoanSubmission(
                nisa, camera.code(), submittedOn, loanPeriod, "Dokumentasi proyek"));
        int secondId = controller.submit(new LoanSubmission(
                bayu, camera.code(), submittedOn, loanPeriod, "Praktikum multimedia"));

        System.out.println("Reservasi sebelum persetujuan = " + inventory.reservationCount());
        controller.approve(firstId, "PET-01");
        controller.approve(secondId, "PET-01");
        System.out.println("Reservasi setelah persetujuan = " + inventory.reservationCount());
        System.out.println("Notifikasi persetujuan = " + notifications.outbox().size());
        notifications.outbox().forEach(System.out::println);
        controller.showSummary(YearMonth.from(submittedOn));
    }
}
