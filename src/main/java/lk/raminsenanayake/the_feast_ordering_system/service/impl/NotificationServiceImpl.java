package lk.raminsenanayake.the_feast_ordering_system.service.impl;

import com.google.firebase.cloud.FirestoreClient;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import lk.raminsenanayake.the_feast_ordering_system.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutionException;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Override
    public void sendWelcomeMessage(String fcmToken) {

        Notification notification = Notification.builder()
                .setTitle("Welcome to The Feast!")
                .setBody("You can now order to your doorstep from the palm of your hand")
                .build();

        Message message = Message.builder()
                .setToken(fcmToken)
                .setNotification(notification)
                .build();

        try {
            FirebaseMessaging.getInstance().send(message);
            log.info("welcome message sent");
        } catch (FirebaseMessagingException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendCreatedOrderMessage(String fcmToken) {
        Notification notification = Notification.builder()
                .setTitle("Order Created!")
                .setBody("Your feast will be ready in a moment.")
                .build();

        Message message = Message.builder()
                .setToken(fcmToken)
                .setNotification(notification)
                .build();

        try {
            FirebaseMessaging.getInstance().send(message);
            log.info("order creation message sent");
        } catch (FirebaseMessagingException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendOrderDeliveredMessage(String uid) {
        try {
            String fcmToken = FirestoreClient.getFirestore().collection("users")
                    .document(uid)
                    .get().get().get("fcmToken", String.class);

            Notification notification = Notification.builder()
                    .setTitle("Order Delivered!")
                    .setBody("Enjoy your food ;)")
                    .build();

            Message message = Message.builder()
                    .setToken(fcmToken)
                    .setNotification(notification)
                    .build();

            try {
                FirebaseMessaging.getInstance().send(message);
                log.info("order delivered message sent");
            } catch (FirebaseMessagingException e) {
                e.printStackTrace();
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }
}
