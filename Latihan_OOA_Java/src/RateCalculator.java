public final class RateCalculator {
    int calculate(Order order) {
        return order.deliveryType().calculateFee(order.parcel().weightKg());
    }
}
