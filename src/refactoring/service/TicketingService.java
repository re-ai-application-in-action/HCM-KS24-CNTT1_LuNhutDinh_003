@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TicketingService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final ShowTimeRepository showTimeRepository;
    private final SeatRepository seatRepository;
    private final TicketMapper ticketMapper;
    private final PricingService pricingService;
    private final DiscountService discountService;
    private final LoyaltyPointService loyaltyPointService;
    private final BookingValidator bookingValidator;

    public TicketResponse bookTicket(BookTicketRequest request) {

        User user =
                userRepository.findById(request.getUserId())
                        .orElseThrow();

        ShowTime show =
                showTimeRepository.findById(
                                request.getShowTimeId())
                        .orElseThrow();

        bookingValidator.validate(request, show);

        log.info("Start booking ticket. UserId={}, ShowId={}",
                user.getId(),
                show.getId());

        BigDecimal totalPrice =
                pricingService.calculateSeatPrice(show, seats);

        log.debug("Seat price calculated: {}", totalPrice);

        totalPrice =
                discountService.applyDiscount(totalPrice, discountCode);

        log.debug("Price after discount: {}", totalPrice);

        loyaltyPointService.reward(user, totalPrice);

        Ticket ticket = ticketRepository.save(ticket);

        log.info("Ticket persisted successfully. TicketId={}",
                ticket.getId());

        notificationService.sendBookingSuccess(user);

        log.info("Booking completed successfully.");

        return ticketMapper.toResponse(ticket);
    }

}