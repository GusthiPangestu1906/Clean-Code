public final class DeliveryBicycle implements DispatchVehicle {
    @Override
    public String dispatch(Parcel parcel) {
        return parcel.id() + " berangkat dengan sepeda";
    }
}
