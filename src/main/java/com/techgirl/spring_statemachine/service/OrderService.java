package com.techgirl.spring_statemachine.service;

import com.techgirl.spring_statemachine.model.Order;
import com.techgirl.spring_statemachine.model.OrderEvents;
import com.techgirl.spring_statemachine.model.OrderStates;
import com.techgirl.spring_statemachine.repository.OrderRepository;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.statemachine.StateMachine;
import org.springframework.statemachine.config.StateMachineFactory;
import org.springframework.statemachine.support.DefaultStateMachineContext;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class OrderService {

    private final StateMachineFactory<OrderStates, OrderEvents> factory;
    private final OrderRepository repository;

    public OrderService(StateMachineFactory<OrderStates, OrderEvents> factory, OrderRepository repository) {
        this.factory = factory;
        this.repository = repository;
    }

    public Order createOrder() {
        Order order = new Order();
        return repository.save(order);
    }

    public OrderStates sendEvent(Long orderId, OrderEvents event) {
        Order order = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        StateMachine<OrderStates, OrderEvents> sm = factory.getStateMachine();
        sm.stop();

        sm.getStateMachineAccessor().doWithAllRegions(access -> {
            access.resetStateMachine(
                    new DefaultStateMachineContext<>(order.getState(), null, null, null)
            );
        });

        sm.start();
        sm.sendEvent(MessageBuilder.withPayload(event).build());

        order.setState(sm.getState().getId());
        repository.save(order);

        return order.getState();
    }
}
