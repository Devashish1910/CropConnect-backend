package com.barbilling.controller;

import com.barbilling.dto.SalesStatsResponse;
import com.barbilling.model.UserRole;
import com.barbilling.service.OrderService;
import com.barbilling.service.RoleGuardService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stats")
public class StatsController {
    private final OrderService orderService;
    private final RoleGuardService roleGuardService;

    public StatsController(OrderService orderService, RoleGuardService roleGuardService) {
        this.orderService = orderService;
        this.roleGuardService = roleGuardService;
    }

    @GetMapping
    public SalesStatsResponse stats(@RequestHeader("X-USER-ROLE") String role,
                                    @RequestParam(defaultValue = "monthly") String range) {
        roleGuardService.requireRole(role, UserRole.MANAGER, UserRole.ADMIN);
        return orderService.stats(range);
    }

    @GetMapping(value = "/download", produces = "text/csv")
    public ResponseEntity<String> download(@RequestHeader("X-USER-ROLE") String role,
                                           @RequestParam(defaultValue = "monthly") String range) {
        roleGuardService.requireRole(role, UserRole.MANAGER, UserRole.ADMIN);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + range + "-sales.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(orderService.statsCsv(range));
    }
}
