@Getter
@Setter
public class BookTicketRequest {

    @NotNull(message = "User id must not be null")
    private Long userId;

    @NotNull(message = "Show time id must not be null")
    private Long showTimeId;

    @NotEmpty(message = "Seat list must not be empty")
    @Size(max = 10, message = "Maximum 10 seats per booking")
    private List<Long> seatIds;

    @Size(max = 20)
    private String discountCode;

}