package lk.raminsenanayake.the_feast_ordering_system.controller;

import lk.raminsenanayake.the_feast_ordering_system.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("api/orders")
public class OrdersController {

    private final OrderService service;

    public OrdersController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void assignOrder(@RequestBody Map<String, String> order) {
        service.assignOrder(order.get("orderId"), order.get("driverId"));
    }
}
