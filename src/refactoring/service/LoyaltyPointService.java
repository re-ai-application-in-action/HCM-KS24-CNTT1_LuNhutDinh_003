// =============================
// LoyaltyPointService.java
// =============================

public void reward(User user, BigDecimal amount) {

    int point = amount
            .divide(POINT_DIVISOR, 0, RoundingMode.DOWN)
            .intValue();

    user.addPoints(point);

    log.info(
            "Reward {} loyalty points to UserId={}",
            point,
            user.getId()
    );
}