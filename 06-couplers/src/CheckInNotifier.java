public final class CheckInNotifier {
    private final NotificationLog log;

    CheckInNotifier(NotificationLog log) {
        this.log = log;
    }

    void send(RoomBooking booking) {
        log.record("Email ke " + booking.memberEmail() + " | Check-in " + booking.id());
    }
}
