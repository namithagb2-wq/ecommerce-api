
package com.j33.ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.j33.ecommerce.entity.Inventory;
import com.j33.ecommerce.service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Add inventory
    @PostMapping("/{productId}")
    public ResponseEntity<Inventory> addInventory(
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        return ResponseEntity.ok(
                inventoryService.addInventory(productId, quantity));
    }

    // Get inventory by product ID
    @GetMapping("/{productId}")
    public ResponseEntity<Inventory> getInventory(
            @PathVariable Long productId) {

        return ResponseEntity.ok(
                inventoryService.getInventory(productId));
    }

    // Update stock
    @PutMapping("/{productId}")
    public ResponseEntity<Inventory> updateStock(
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        return ResponseEntity.ok(
                inventoryService.updateStock(productId, quantity));
    }

    // Increase stock
    @PutMapping("/{productId}/increase")
    public ResponseEntity<Inventory> increaseStock(
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        return ResponseEntity.ok(
                inventoryService.increaseStock(productId, quantity));
    }

    // Decrease stock
    @PutMapping("/{productId}/decrease")
    public ResponseEntity<Inventory> decreaseStock(
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        return ResponseEntity.ok(
                inventoryService.decreaseStock(productId, quantity));
    }

    // Get low-stock products
    @GetMapping("/low-stock")
    public ResponseEntity<List<Inventory>> getLowStockProducts() {

        return ResponseEntity.ok(
                inventoryService.getLowStockProducts());
    }
}
