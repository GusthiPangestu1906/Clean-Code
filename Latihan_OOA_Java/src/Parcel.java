public record Parcel(String id, int weightKg) {
    public Parcel {
        if (weightKg < 1) {
            throw new IllegalArgumentException("Berat paket minimal 1 kg.");
        }
    }
}
