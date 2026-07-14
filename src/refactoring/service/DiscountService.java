// =============================
// DiscountService.java
// =============================

@Service
public class DiscountService {

    private static final BigDecimal STUDENT_RATE = BigDecimal.valueOf(0.9);

    private static final BigDecimal FESTIVAL_DISCOUNT = BigDecimal.valueOf(40_000);

    public BigDecimal applyDiscount(BigDecimal amount, String discountCode) {
        if (discountCode == null || discountCode.isBlank()) {
            return amount;
        }

        DiscountType discount = DiscountType.from(discountCode)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Invalid discount code"));

        log.info("Apply {}", discount);

        return switch (discount) {

            case STUDENT -> amount.multiply(STUDENT_RATE);

            case FESTIVAL -> amount.subtract(FESTIVAL_DISCOUNT);
        };
    }
}