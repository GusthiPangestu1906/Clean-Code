public final class Workshop {
    private static final int CAMPUS_MEMBER_DISCOUNT = 10_000;

    private final String title;
    private final int baseFee;
    private final String accessCode;
    private final String room;

    Workshop(String title, int baseFee, String accessCode, String room) {
        this.title = title;
        this.baseFee = baseFee;
        this.accessCode = accessCode;
        this.room = room;
    }

    String title() {
        return title;
    }

    int baseFee() {
        return baseFee;
    }

    String accessCode() {
        return accessCode;
    }

    String room() {
        return room;
    }

    int calculateFee(Attendee attendee) {
        int discount = attendee.campusMember() ? CAMPUS_MEMBER_DISCOUNT : 0;
        return baseFee - discount;
    }

    AdmissionPass issuePass(Attendee attendee) {
        return new AdmissionPass(this, attendee);
    }
}
