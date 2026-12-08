import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LoanRequestService {
    private static final int MAX_LOAN_DAYS = 7;

    private final Inventory inventory;
    private final LoanRequestRepository repository;
    private final NotificationService notifications;

    LoanRequestService(Inventory inventory, LoanRequestRepository repository,
                       NotificationService notifications) {
        this.inventory = inventory;
        this.repository = repository;
        this.notifications = notifications;
    }

    LoanRequest submitRequest(LoanSubmission submission) {
        validateSubmission(submission);
        Equipment equipment = findAvailableEquipment(submission.equipmentCode(), submission.period());
        LoanRequest request = LoanRequest.fromSubmission(repository.nextId(), equipment, submission);
        repository.save(request);
        return request;
    }

    private void validateSubmission(LoanSubmission submission) {
        if (submission == null || submission.student() == null || submission.student().id().isBlank()) {
            throw new IllegalArgumentException("Peminjam wajib diisi.");
        }
        if (submission.purpose() == null || submission.purpose().isBlank()) {
            throw new IllegalArgumentException("Tujuan peminjaman wajib diisi.");
        }
        DateRange period = submission.period();
        if (period == null) {
            throw new IllegalArgumentException("Periode peminjaman wajib diisi.");
        }
        if (period.startDate().isBefore(submission.submittedOn())) {
            throw new IllegalArgumentException("Periode peminjaman tidak valid.");
        }
        if (period.durationInDays() > MAX_LOAN_DAYS) {
            throw new IllegalArgumentException("Peminjaman maksimal tujuh hari.");
        }
    }

    private Equipment findAvailableEquipment(String equipmentCode, DateRange period) {
        Equipment equipment = inventory.findEquipment(equipmentCode);
        if (!inventory.isAvailable(equipment, period)) {
            throw new IllegalArgumentException("Alat sudah dipesan pada periode tersebut.");
        }
        return equipment;
    }

    LoanRequest findRequest(int requestId) {
        return repository.find(requestId);
    }

    boolean approveRequest(int requestId, String staffId) {
        LoanRequest request = repository.find(requestId);
        if (!request.isPending() || !inventory.isAvailable(request.equipment(), request.period())) {
            return false;
        }

        inventory.reserve(requestId, request.equipment(), request.period());
        request.markApproved(staffId);
        notifications.recordApproval(request);
        return true;
    }

    String generateMonthlySummary(YearMonth month) {
        List<LoanRequest> requests = selectRequestsForMonth(month);
        Map<LoanStatus, Integer> totals = countRequestsByStatus(requests);
        return formatSummary(month, totals);
    }

    private List<LoanRequest> selectRequestsForMonth(YearMonth month) {
        return repository.all().stream()
                .filter(request -> YearMonth.from(request.submittedOn()).equals(month))
                .toList();
    }

    private Map<LoanStatus, Integer> countRequestsByStatus(List<LoanRequest> requests) {
        Map<LoanStatus, Integer> totals = new LinkedHashMap<>();
        totals.put(LoanStatus.APPROVED, 0);
        totals.put(LoanStatus.PENDING, 0);
        for (LoanRequest request : requests) {
            totals.merge(request.status(), 1, Integer::sum);
        }
        return totals;
    }

    private String formatSummary(YearMonth month, Map<LoanStatus, Integer> totals) {
        StringBuilder summary = new StringBuilder("Ringkasan " + month);
        totals.forEach((status, count) -> summary.append("\n").append(status.label())
                .append(" = ").append(count));
        return summary.toString();
    }
}
