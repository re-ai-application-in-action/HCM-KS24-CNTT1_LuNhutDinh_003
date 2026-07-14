// =============================
// TicketController.java
// =============================

@RestController
@RequiredArgsConstructor
@RequestMapping("/tickets")
@Slf4j
public class TicketController {

    private final TicketingService ticketingService;

    @PostMapping
    public TicketResponse bookTicket(@Valid @RequestBody BookTicketRequest request) {

        return ticketingService.bookTicket(request);
    }
}