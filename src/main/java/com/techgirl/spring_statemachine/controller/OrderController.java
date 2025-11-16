package com.techgirl.spring_statemachine.controller;

import com.techgirl.spring_statemachine.model.Order;
import com.techgirl.spring_statemachine.model.OrderEvents;
import com.techgirl.spring_statemachine.model.OrderStates;
import com.techgirl.spring_statemachine.service.OrderService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/order")
public class OrderController {


    private final OrderService orderService;


    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    @PostMapping("/create")
    public Order create() {
        return orderService.createOrder();
    }

    @PostMapping("/{id}/event")
    public OrderStates trigger(@PathVariable Long id, @RequestParam OrderEvents event) {
        return orderService.sendEvent(id, event);
    }
}