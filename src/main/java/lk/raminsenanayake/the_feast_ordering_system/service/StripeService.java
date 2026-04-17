package lk.raminsenanayake.the_feast_ordering_system.service;

import lk.raminsenanayake.the_feast_ordering_system.model.CreatePaymentResponse;

public interface StripeService {
    CreatePaymentResponse createPaymentIntent(double total);
}
