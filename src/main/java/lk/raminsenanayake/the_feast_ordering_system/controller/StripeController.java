package lk.raminsenanayake.the_feast_ordering_system.controller;

import lk.raminsenanayake.the_feast_ordering_system.model.CreatePaymentResponse;
import lk.raminsenanayake.the_feast_ordering_system.service.StripeService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/stripe")
public class StripeController {

    private final StripeService service;

    public StripeController(StripeService service) {
        this.service = service;
    }

    @PostMapping(value = "create-payment-intent",consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<CreatePaymentResponse> createPaymentResponse(double total) {
        return ResponseEntity.ok(service.createPaymentIntent(total));
    }
}
