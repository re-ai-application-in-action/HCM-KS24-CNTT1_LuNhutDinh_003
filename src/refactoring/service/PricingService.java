// =============================
// PricingService.java
// =============================

@Service
@Slf4j
public class PricingService {

    public BigDecimal calculateSeatPrice(
            ShowTime show,
            List<Seat> seats) {

        log.debug("Calculating ticket price...");

        BigDecimal total = BigDecimal.ZERO;

        for (Seat seat : seats) {

            BigDecimal seatPrice = show.getBasePrice()
                    .add(seat.getType().getAdditionalPrice());

            total = total.add(seatPrice);

            log.trace("SeatType={}, Price={}",
                    seat.getType(),
                    seatPrice);
        }

        log.debug("Total price={}", total);

        return total;
    }

}