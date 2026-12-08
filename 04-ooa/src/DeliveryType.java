public enum DeliveryType {
    REGULAR {
        @Override
        int calculateFee(int weightKg) {
            return 8_000 + 2_000 * weightKg;
        }

        @Override
        int estimateHours() {
            return 24;
        }
    },
    EXPRESS {
        @Override
        int calculateFee(int weightKg) {
            return 15_000 + 4_000 * weightKg;
        }

        @Override
        int estimateHours() {
            return 4;
        }
    };

    abstract int calculateFee(int weightKg);

    abstract int estimateHours();
}
