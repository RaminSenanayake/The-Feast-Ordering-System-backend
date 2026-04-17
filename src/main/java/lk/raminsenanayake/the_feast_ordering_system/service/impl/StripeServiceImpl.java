package lk.raminsenanayake.the_feast_ordering_system.service.impl;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import lk.raminsenanayake.the_feast_ordering_system.model.CreatePaymentResponse;
import lk.raminsenanayake.the_feast_ordering_system.service.StripeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StripeServiceImpl implements StripeService {

    @Value("${stripe.secret-key}")
    private String secretKey;

    @Override
    public CreatePaymentResponse createPaymentIntent(double total) {

        Stripe.apiKey = secretKey;
        log.info("total: {}", total);
        PaymentIntentCreateParams params =
                PaymentIntentCreateParams.builder()
                        .setAmount((long) (total*100))
                        .setCurrency("lkr")
                        .build();

        PaymentIntent paymentIntent = null;
        try {
             paymentIntent = PaymentIntent.create(params);
        } catch (StripeException e) {
            log.error("payment intent creation failed: ",e);
        }

        return new CreatePaymentResponse(paymentIntent.getClientSecret(), paymentIntent.getId());
    }
}
