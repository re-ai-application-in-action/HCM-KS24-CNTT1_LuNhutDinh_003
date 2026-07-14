@Getter
@Setter
@Builder
public class BookTicketResponse {

    private Long ticketId;

    private BigDecimal totalPrice;

    private String movieName;

    private LocalDateTime showTime;

}