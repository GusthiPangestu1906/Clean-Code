import java.util.Map;

public final class DispatchService {
    private static final String NOTIFICATION_SUBJECT = "Status pengiriman";

    private final RateCalculator rates;
    private final DeliveryPromise promises;
    private final Map<String, Notifier> notifiers;

    DispatchService(RateCalculator rates, DeliveryPromise promises, Map<String, Notifier> notifiers) {
        this.rates = rates;
        this.promises = promises;
        this.notifiers = Map.copyOf(notifiers);
    }

    void process(Order order, DispatchVehicle vehicle) {
        int fee = rates.calculate(order);
        int hours = promises.estimateHours(order);
        String departure = vehicle.dispatch(order.parcel());
        String trackingMessage = buildTrackingMessage(order, fee, hours);

        System.out.println(departure);
        System.out.println(notifyRecipient(order, trackingMessage));
    }

    private String buildTrackingMessage(Order order, int fee, int hours) {
        return order.parcel().id() + " | " + order.deliveryType()
                + " | Rp" + fee + " | estimasi " + hours + " jam";
    }

    private String notifyRecipient(Order order, String trackingMessage) {
        Notifier notifier = notifiers.get(order.channel());
        if (notifier == null) {
            throw new IllegalArgumentException("Kanal notifikasi tidak dikenal: " + order.channel());
        }
        return notifier.send(order.contact(), NOTIFICATION_SUBJECT, trackingMessage);
    }
}
