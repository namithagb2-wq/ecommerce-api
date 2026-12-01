
package com.j33.ecommerce.service;

import java.util.Optional;

import com.j33.ecommerce.entity.Payment;

public interface PaymentService {

    Payment makePayment(Long orderId, String paymentMethod);

    Optional<Payment> getPaymentByOrderId(Long orderId);

    Payment updatePaymentStatus(Long paymentId, String status);
}
