package lk.raminsenanayake.the_feast_ordering_system.service;

public interface NotificationService {
    void sendWelcomeMessage(String fcmToken);
    void sendCreatedOrderMessage(String fcmToken);
    void sendOrderDeliveredMessage(String uid);
}
