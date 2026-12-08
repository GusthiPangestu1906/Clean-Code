public final class AdmissionPass {
    private final Workshop workshop;
    private final Attendee attendee;

    AdmissionPass(Workshop workshop, Attendee attendee) {
        this.workshop = workshop;
        this.attendee = attendee;
    }

    @Override
    public String toString() {
        int displayedFee = workshop.calculateFee(attendee);
        return "Tiket " + workshop.accessCode() + " | " + workshop.title() + " | "
                + attendee.name() + " | ruang " + workshop.room() + " | Rp" + displayedFee;
    }
}
