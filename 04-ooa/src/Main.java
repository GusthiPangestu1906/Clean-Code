import java.util.Map;

public final class Main {
    public static void main(String[] args) {
        Map<String, Notifier> notifiers = Map.of(
                "EMAIL", new EmailNotifier(),
                "SMS", new SmsNotifier()
        );
        DispatchService service = new DispatchService(
                new RateCalculator(), new DeliveryPromise(), notifiers);

        DispatchVehicle bicycle = new DeliveryBicycle();
        DeliveryVan van = new DeliveryVan();
        van.refuel(2);

        Order regular = new Order(new Parcel("PK-101", 2),
                DeliveryType.REGULAR, "nisa@example.com", "EMAIL");
        Order express = new Order(new Parcel("PK-102", 3),
                DeliveryType.EXPRESS, "081234567890", "SMS");

        service.process(regular, bicycle);
        service.process(express, van);
    }
}
