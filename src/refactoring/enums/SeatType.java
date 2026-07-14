// =============================
// SeatType.java
// =============================
public enum SeatType {

    NORMAL(BigDecimal.ZERO),
    VIP(BigDecimal.valueOf(20_000)),
    SWEETBOX(BigDecimal.valueOf(50_000));

    private final BigDecimal additionalPrice;

    SeatType(BigDecimal additionalPrice) {
        this.additionalPrice = additionalPrice;
    }

    public BigDecimal getAdditionalPrice() {
        return additionalPrice;
    }
}