public enum LoanStatus {
    PENDING("Menunggu Persetujuan"),
    APPROVED("Disetujui");

    private final String label;

    LoanStatus(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
