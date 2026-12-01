
package com.j33.ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.dto.PaymentRequest;
import com.j33.ecommerce.entity.Payment;
import com.j33.ecommerce.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // MAKE PAYMENT
    @PostMapping("/make")
    public ResponseEntity<Payment> makePayment(
            @RequestBody PaymentRequest request) {

        Payment payment = paymentService.makePayment(
                request.getOrderId(),
                request.getPaymentMethod()
        );

        return ResponseEntity.ok(payment);
    }

    // GET PAYMENT BY ORDER ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<Payment> getPaymentByOrderId(
            @PathVariable Long orderId) {

        return paymentService.getPaymentByOrderId(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE PAYMENT STATUS
    @PutMapping("/{paymentId}/status")
    public ResponseEntity<Payment> updatePaymentStatus(
            @PathVariable Long paymentId,
            @RequestParam String status) {

        Payment payment = paymentService.updatePaymentStatus(
                paymentId, status);

        return ResponseEntity.ok(payment);
    }
}
