package lk.raminsenanayake.the_feast_ordering_system.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePaymentResponse {
    private String clientSecret, paymentIntentId;
}
