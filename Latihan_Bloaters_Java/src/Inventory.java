import java.util.ArrayList;
import java.util.List;

public final class Inventory {
    private final List<Equipment> equipment;
    private final List<Reservation> reservations = new ArrayList<>();

    Inventory(List<Equipment> equipment) {
        this.equipment = List.copyOf(equipment);
    }

    Equipment findEquipment(String code) {
        return equipment.stream().filter(item -> item.code().equals(code))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Alat tidak ditemukan."));
    }

    boolean isAvailable(Equipment item, DateRange period) {
        for (Reservation reservation : reservations) {
            if (reservation.equipment().equals(item)
                    && reservation.period().overlaps(period)) {
                return false;
            }
        }
        return true;
    }

    void reserve(int requestId, Equipment item, DateRange period) {
        reservations.add(new Reservation(requestId, item, period));
    }

    int reservationCount() {
        return reservations.size();
    }
}
