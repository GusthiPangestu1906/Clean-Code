import java.time.LocalDate;

public record LoanSubmission(
        Student student,
        String equipmentCode,
        LocalDate submittedOn,
        DateRange period,
        String purpose
) {}
