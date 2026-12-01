
package com.j33.ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.entity.OrderTracking;
import com.j33.ecommerce.service.OrderTrackingService;

@RestController
@RequestMapping("/api/tracking")
public class OrderTrackingController {

    private final OrderTrackingService trackingService;

    public OrderTrackingController(
            OrderTrackingService trackingService) {
        this.trackingService = trackingService;
    }

    // Add tracking update
    @PostMapping("/{orderId}")
    public ResponseEntity<OrderTracking> addTrackingUpdate(
            @PathVariable Long orderId,
            @RequestParam String status,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String location) {

        return ResponseEntity.ok(
                trackingService.addTrackingUpdate(
                        orderId, status, description, location));
    }

    // Get order tracking history
    @GetMapping("/{orderId}")
    public ResponseEntity<List<OrderTracking>> getTrackingHistory(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                trackingService.getTrackingHistory(orderId));
    }
}
