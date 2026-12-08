public final class RegistrationDesk {
    private final PaymentLedger ledger;

    RegistrationDesk(PaymentLedger ledger) {
        this.ledger = ledger;
    }

    AdmissionPass register(Workshop workshop, Attendee attendee) {
        checkEligibility(attendee);
        int chargedFee = ledger.recordPayment(workshop, attendee);
        System.out.println("Pembayaran " + attendee.name() + " | Rp" + chargedFee);
        return workshop.issuePass(attendee);
    }

    private void checkEligibility(Attendee attendee) {
        if (attendee.age() < 16) {
            throw new IllegalArgumentException("Usia minimal 16 tahun.");
        }
    }
}
