import java.time.YearMonth;

public final class LoanRequestController {
    private final LoanRequestService service;

    LoanRequestController(LoanRequestService service) {
        this.service = service;
    }

    int submit(LoanSubmission submission) {
        LoanRequest request = service.submitRequest(submission);
        System.out.printf("Pengajuan #%d (%s): %s%n",
                request.id(), request.student().name(), request.status().label());
        return request.id();
    }

    void approve(int requestId, String staffId) {
        boolean approved = service.approveRequest(requestId, staffId);
        LoanRequest request = service.findRequest(requestId);
        if (approved) {
            System.out.printf("Pengajuan #%d: %s oleh %s%n",
                    request.id(), request.status().label(), request.approvedBy());
        } else {
            System.out.printf("Persetujuan #%d gagal. Status: %s%n",
                    request.id(), request.status().label());
        }
    }

    void showSummary(YearMonth month) {
        System.out.println(service.generateMonthlySummary(month));
    }
}
