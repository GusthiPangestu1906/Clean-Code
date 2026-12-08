import java.time.LocalTime;

public final class CheckInService {
    private final BookingRepository repository;
    private final AccessPassPrinter printer;
    private final CheckInNotifier notifier;

    CheckInService(BookingRepository repository, AccessPassPrinter printer,
                   CheckInNotifier notifier) {
        this.repository = repository;
        this.printer = printer;
        this.notifier = notifier;
    }

    boolean checkIn(String bookingId, LocalTime arrival) {
        RoomBooking booking = repository.find(bookingId);
        if (booking.isCheckedIn()) {
            System.out.println(bookingId + " sudah check-in.");
            return false;
        }
        if (!booking.isWithinSchedule(arrival)) {
            System.out.println(bookingId + " di luar jadwal.");
            return false;
        }

        int fee = booking.calculateFee();
        booking.markCheckedIn(arrival);
        printer.print(booking, fee);
        notifier.send(booking);
        return true;
    }
}
