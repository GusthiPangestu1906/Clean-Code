import java.util.HashMap;
import java.util.Map;

public final class BookingRepository {
    private final Map<String, RoomBooking> bookings = new HashMap<>();

    void save(RoomBooking booking) {
        bookings.put(booking.id(), booking);
    }

    RoomBooking find(String bookingId) {
        RoomBooking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Reservasi tidak ditemukan.");
        }
        return booking;
    }
}
