import java.time.LocalTime;

public final class Main {
    public static void main(String[] args) {
        BookingRepository repository = new BookingRepository();
        Member member = new Member("Raka", new Contact("raka@example.com"));
        MeetingRoom room = new MeetingRoom("R-2", 50_000);
        RoomBooking booking = new RoomBooking("BK-101", member, room,
                LocalTime.of(9, 0), LocalTime.of(10, 30));
        repository.save(booking);

        NotificationLog log = new NotificationLog();
        CheckInService service = new CheckInService(repository,
                new AccessPassPrinter(), new CheckInNotifier(log));

        service.checkIn("BK-101", LocalTime.of(8, 50));
        service.checkIn("BK-101", LocalTime.of(9, 5));
        service.checkIn("BK-101", LocalTime.of(9, 10));
        log.messages().forEach(System.out::println);
        System.out.println("Total notifikasi: " + log.messages().size());
    }
}
