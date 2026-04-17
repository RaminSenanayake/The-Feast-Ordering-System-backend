package lk.raminsenanayake.the_feast_ordering_system.controller;

import lk.raminsenanayake.the_feast_ordering_system.service.NotificationService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/message")
public class MessagingController {

    private final NotificationService service;

    public MessagingController(NotificationService service) {
        this.service = service;
    }

    @PostMapping(path = "welcome", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public void sendWelcomeMessage(String fcmToken) {
        service.sendWelcomeMessage(fcmToken);
    }

    @PostMapping(path = "create-order", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public void sendCreatedOrderMessage(String fcmToken) {
        service.sendCreatedOrderMessage(fcmToken);
    }

    @PostMapping(path = "order-delivered", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    private void sendOrderDeliveredMessage(String uid) {
        service.sendOrderDeliveredMessage(uid);
    }
}
