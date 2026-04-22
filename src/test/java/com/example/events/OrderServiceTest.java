package com.example.events;

import com.example.events.dto.OrderDto;
import com.example.events.model.Order;
import com.example.events.model.OrderStatus;
import com.example.events.producer.OrderEventProducer;
import com.example.events.repository.OrderRepository;
import com.example.events.service.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock OrderRepository orderRepo;
    @Mock OrderEventProducer producer;
    @InjectMocks OrderService orderService;

    @Test
    void create_shouldSaveAndPublishEvent() {
        OrderDto.CreateRequest req = new OrderDto.CreateRequest();
        req.setCustomerId("cust-1"); req.setProductId("prod-1");
        req.setQuantity(2); req.setTotalAmount(new BigDecimal("99.99"));

        Order saved = Order.builder().id("order-1").customerId("cust-1")
            .productId("prod-1").quantity(2).totalAmount(new BigDecimal("99.99"))
            .status(OrderStatus.PENDING).build();

        when(orderRepo.save(any())).thenReturn(saved);

        Order result = orderService.create(req);

        assertEquals("order-1", result.getId());
        assertEquals(OrderStatus.PENDING, result.getStatus());
        verify(producer, times(1)).publishOrderCreated(any());
    }
}
