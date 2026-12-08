public final class DeliveryPromise {
    int estimateHours(Order order) {
        return order.deliveryType().estimateHours();
    }
}
