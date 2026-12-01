
package com.j33.ecommerce.service;

import java.util.List;

import com.j33.ecommerce.entity.OrderTracking;

public interface OrderTrackingService {

    OrderTracking addTrackingUpdate(
            Long orderId,
            String status,
            String description,
            String location);

    List<OrderTracking> getTrackingHistory(Long orderId);

}
