package com.barbilling.controller;

import com.barbilling.dto.CreateOrderRequest;
import com.barbilling.model.BarOrder;
import com.barbilling.model.UserRole;
import com.barbilling.service.OrderService;
import com.barbilling.service.RoleGuardService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    private final RoleGuardService roleGuardService;

    public OrderController(OrderService orderService, RoleGuardService roleGuardService) {
        this.orderService = orderService;
        this.roleGuardService = roleGuardService;
    }

    @PostMapping
    public BarOrder create(@RequestHeader("X-USER-ROLE") String role, @Valid @RequestBody CreateOrderRequest req) {
        UserRole by = roleGuardService.requireRole(role, UserRole.WAITER, UserRole.MANAGER, UserRole.ADMIN);
        return orderService.createOrder(req.getTableNumber(), req.getItems(), by);
    }

    @GetMapping
    public List<BarOrder> all(@RequestHeader("X-USER-ROLE") String role) {
        roleGuardService.requireRole(role, UserRole.MANAGER, UserRole.ADMIN);
        return orderService.getAllOrders();
    }
}
