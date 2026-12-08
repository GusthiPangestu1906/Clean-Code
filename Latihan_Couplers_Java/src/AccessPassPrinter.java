public final class AccessPassPrinter {
    void print(RoomBooking booking, int fee) {
        System.out.printf("Akses %s | ruang %s | masuk %s | Rp%d%n",
                booking.id(), booking.roomCode(), booking.checkedInAt(), fee);
    }
}
