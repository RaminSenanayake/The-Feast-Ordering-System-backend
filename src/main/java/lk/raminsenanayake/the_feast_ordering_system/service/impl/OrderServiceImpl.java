package lk.raminsenanayake.the_feast_ordering_system.service.impl;

import com.google.cloud.firestore.SetOptions;
import com.google.firebase.cloud.FirestoreClient;
import lk.raminsenanayake.the_feast_ordering_system.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.concurrent.ExecutionException;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public void assignOrder(String orderId, String driverId) {
        try {
            FirestoreClient.getFirestore().collection("orders")
                    .whereEqualTo("orderId", orderId)
                    .get().get().getDocuments().get(0)
                    .getReference()
                    .set(new HashMap<>() {{
                        put("assignedTo", driverId);
                    }}, SetOptions.merge());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }


    }
}
