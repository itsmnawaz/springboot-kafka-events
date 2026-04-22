package com.example.events.controller;

import com.example.events.dto.OrderDto;
import com.example.events.model.Order;
import com.example.events.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<Order> findAll() { return orderService.findAll(); }

    @GetMapping("/{id}")
    public Order findById(@PathVariable String id) { return orderService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@Valid @RequestBody OrderDto.CreateRequest req) { return orderService.create(req); }

    @PatchMapping("/{id}/status")
    public Order updateStatus(@PathVariable String id, @Valid @RequestBody OrderDto.UpdateStatusRequest req) {
        return orderService.updateStatus(id, req);
    }
}
