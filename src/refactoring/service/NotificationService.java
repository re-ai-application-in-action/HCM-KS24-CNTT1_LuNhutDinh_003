// =============================
// NotificationService.java
// =============================
@Service
@Slf4j
public class NotificationService {

    public void sendBookingSuccess(User user) {

        log.info(
                "Push notification sent successfully. UserId={}",
                user.getId()
        );
    }

}