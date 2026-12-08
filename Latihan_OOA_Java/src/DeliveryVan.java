public final class DeliveryVan implements DispatchVehicle {
    private int fuelLiters;

    void refuel(int liters) {
        if (liters < 1) {
            throw new IllegalArgumentException("Jumlah bahan bakar harus positif.");
        }
        fuelLiters += liters;
    }

    @Override
    public String dispatch(Parcel parcel) {
        if (fuelLiters == 0) {
            throw new IllegalStateException("Van kehabisan bahan bakar.");
        }
        fuelLiters--;
        return parcel.id() + " berangkat dengan van";
    }
}
