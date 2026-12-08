import java.time.LocalDate;

public final class LoanRequest {
    private final int id;
    private final Student student;
    private final Equipment equipment;
    private final LocalDate submittedOn;
    private final DateRange period;
    private final String purpose;
    private LoanStatus status = LoanStatus.PENDING;
    private String approvedBy;

    private LoanRequest(int id, Student student, Equipment equipment, LocalDate submittedOn,
                        DateRange period, String purpose) {
        this.id = id;
        this.student = student;
        this.equipment = equipment;
        this.submittedOn = submittedOn;
        this.period = period;
        this.purpose = purpose;
    }

    static LoanRequest fromSubmission(int id, Equipment equipment, LoanSubmission submission) {
        return new LoanRequest(
                id,
                submission.student(),
                equipment,
                submission.submittedOn(),
                submission.period(),
                submission.purpose().strip()
        );
    }

    int id() {
        return id;
    }

    Student student() {
        return student;
    }

    Equipment equipment() {
        return equipment;
    }

    LocalDate submittedOn() {
        return submittedOn;
    }

    DateRange period() {
        return period;
    }

    String purpose() {
        return purpose;
    }

    LoanStatus status() {
        return status;
    }

    String approvedBy() {
        return approvedBy;
    }

    boolean isPending() {
        return status == LoanStatus.PENDING;
    }

    void markApproved(String staffId) {
        status = LoanStatus.APPROVED;
        approvedBy = staffId;
    }
}
