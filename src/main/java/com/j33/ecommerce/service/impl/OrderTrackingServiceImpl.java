
package com.j33.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Order;
import com.j33.ecommerce.entity.OrderTracking;
import com.j33.ecommerce.repository.OrderRepository;
import com.j33.ecommerce.repository.OrderTrackingRepository;
import com.j33.ecommerce.service.OrderTrackingService;

@Service
@Transactional
public class OrderTrackingServiceImpl implements OrderTrackingService {

    private final OrderTrackingRepository trackingRepository;
    private final OrderRepository orderRepository;

    public OrderTrackingServiceImpl(
            OrderTrackingRepository trackingRepository,
            OrderRepository orderRepository) {

        this.trackingRepository = trackingRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public OrderTracking addTrackingUpdate(
            Long orderId,
            String status,
            String description,
            String location) {

        if (status == null || status.trim().isEmpty()) {
            throw new RuntimeException("Order status is required");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        String normalizedStatus = status.trim().toUpperCase();

        if (!List.of("PENDING", "PROCESSING", "SHIPPED",
                "OUT_FOR_DELIVERY", "DELIVERED", "CANCELLED")
                .contains(normalizedStatus)) {
            throw new RuntimeException("Invalid order tracking status");
        }

        OrderTracking tracking = new OrderTracking();
        tracking.setOrder(order);
        tracking.setStatus(normalizedStatus);
        tracking.setDescription(description);
        tracking.setLocation(location);

        OrderTracking savedTracking =
                trackingRepository.save(tracking);

        order.setStatus(normalizedStatus);
        orderRepository.save(order);

        return savedTracking;
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderTracking> getTrackingHistory(Long orderId) {

        if (!orderRepository.existsById(orderId)) {
            throw new RuntimeException("Order not found");
        }

        return trackingRepository
                .findByOrder_IdOrderByUpdatedAtDesc(orderId);
    }
}
