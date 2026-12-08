import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public final class RoomBooking {
    private final String id;
    private final Member member;
    private final MeetingRoom room;
    private final LocalTime startsAt;
    private final LocalTime endsAt;
    private boolean checkedIn;
    private LocalTime checkedInAt;

    RoomBooking(String id, Member member, MeetingRoom room,
                LocalTime startsAt, LocalTime endsAt) {
        this.id = id;
        this.member = member;
        this.room = room;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
    }

    String id() { return id; }
    Member member() { return member; }
    MeetingRoom room() { return room; }
    LocalTime startsAt() { return startsAt; }
    LocalTime endsAt() { return endsAt; }
    boolean isCheckedIn() { return checkedIn; }
    LocalTime checkedInAt() { return checkedInAt; }

    String roomCode() {
        return room.code();
    }

    String memberEmail() {
        return member.email();
    }

    boolean isWithinSchedule(LocalTime arrival) {
        return !arrival.isBefore(startsAt) && arrival.isBefore(endsAt);
    }

    void markCheckedIn(LocalTime arrival) {
        this.checkedInAt = arrival;
        this.checkedIn = true;
    }

    int calculateFee() {
        long minutes = ChronoUnit.MINUTES.between(startsAt, endsAt);
        long billedHours = (minutes + 59) / 60;
        return Math.toIntExact(billedHours * room.hourlyRate());
    }
}
