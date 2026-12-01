
package com.j33.ecommerce.service.impl;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Order;
import com.j33.ecommerce.entity.Payment;
import com.j33.ecommerce.repository.OrderRepository;
import com.j33.ecommerce.repository.PaymentRepository;
import com.j33.ecommerce.service.PaymentService;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            OrderRepository orderRepository) {

        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    // MAKE PAYMENT
    @Override
    public Payment makePayment(Long orderId, String paymentMethod) {

        if (paymentMethod == null || paymentMethod.isBlank()) {
            throw new RuntimeException("Payment method is required");
        }

        if (paymentRepository.existsByOrder_Id(orderId)) {
            throw new RuntimeException(
                    "Payment already exists for this order");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        Payment payment = new Payment();

        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus("SUCCESS");
        payment.setTransactionId(UUID.randomUUID().toString());

        return paymentRepository.save(payment);
    }

    // GET PAYMENT BY ORDER ID
    @Override
    @Transactional(readOnly = true)
    public Optional<Payment> getPaymentByOrderId(Long orderId) {

        return paymentRepository.findByOrder_Id(orderId);
    }

    // UPDATE PAYMENT STATUS
    @Override
    public Payment updatePaymentStatus(Long paymentId, String status) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));

        if (status == null || status.isBlank()) {
            throw new RuntimeException("Payment status is required");
        }

        payment.setPaymentStatus(status.toUpperCase());

        return paymentRepository.save(payment);
    }
}
