public final class PricePreview {
    String quote(Workshop workshop, Attendee attendee) {
        return "Estimasi " + attendee.name() + " | Rp" + workshop.calculateFee(attendee);
    }
}
