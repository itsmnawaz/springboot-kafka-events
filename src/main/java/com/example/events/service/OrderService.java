package com.example.events.service;

import com.example.events.dto.OrderDto;
import com.example.events.dto.OrderEvent;
import com.example.events.model.Order;
import com.example.events.model.OrderStatus;
import com.example.events.producer.OrderEventProducer;
import com.example.events.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final OrderEventProducer producer;

    public List<Order> findAll() { return orderRepo.findAll(); }

    public Order findById(String id) {
        return orderRepo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found: " + id));
    }

    @Transactional
    public Order create(OrderDto.CreateRequest req) {
        Order order = Order.builder()
            .customerId(req.getCustomerId()).productId(req.getProductId())
            .quantity(req.getQuantity()).totalAmount(req.getTotalAmount())
            .status(OrderStatus.PENDING).build();
        order = orderRepo.save(order);
        producer.publishOrderCreated(toEvent(order, "ORDER_CREATED"));
        return order;
    }

    @Transactional
    public Order updateStatus(String id, OrderDto.UpdateStatusRequest req) {
        Order order = findById(id);
        order.setStatus(req.getStatus());
        order = orderRepo.save(order);
        if (req.getStatus() == OrderStatus.CANCELLED) {
            producer.publishOrderCancelled(toEvent(order, "ORDER_CANCELLED"));
        } else {
            producer.publishOrderUpdated(toEvent(order, "ORDER_UPDATED"));
        }
        return order;
    }

    private OrderEvent toEvent(Order o, String type) {
        return OrderEvent.builder().eventType(type).orderId(o.getId())
            .customerId(o.getCustomerId()).productId(o.getProductId())
            .quantity(o.getQuantity()).totalAmount(o.getTotalAmount())
            .status(o.getStatus()).occurredAt(LocalDateTime.now()).build();
    }
}
