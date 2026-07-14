@Service
@RequiredArgsConstructor
public class BookingValidator {

    private final ShowTimeRepository showTimeRepository;

    public void validate(BookTicketRequest request, ShowTime showTime) {
        validateSeat(request);
        validateShowTime(showTime);
    }

    private void validateSeat(BookTicketRequest request) {
        if (request.getSeatIds().isEmpty()) {
            throw new IllegalArgumentException("Seat list cannot be empty");
        }
    }

    private void validateShowTime(ShowTime showTime) {
        LocalDateTime now = LocalDateTime.now();

        if (showTime.getStartTime().isBefore(now)) {
            throw new IllegalArgumentException("Cannot book past show");
        }

        if (showTime.getStartTime().isAfter(now.plusMonths(6))) {
            throw new IllegalArgumentException("Show time is too far in future");
        }
    }

}