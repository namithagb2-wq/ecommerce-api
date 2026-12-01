
package com.j33.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.j33.ecommerce.entity.Inventory;
import com.j33.ecommerce.entity.Product;
import com.j33.ecommerce.repository.InventoryRepository;
import com.j33.ecommerce.repository.ProductRepository;
import com.j33.ecommerce.service.InventoryService;

@Service
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    public InventoryServiceImpl(
            InventoryRepository inventoryRepository,
            ProductRepository productRepository) {

        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
    }

    // Synchronize inventory quantity with product stock
    private void syncProductStock(Long productId, Integer quantity) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        product.setStockQuantity(quantity);

        productRepository.save(product);
    }

    // 1. Add Inventory
    @Override
    public Inventory addInventory(Long productId, Integer quantity) {

        if (quantity == null || quantity < 0) {
            throw new RuntimeException(
                    "Quantity cannot be negative");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        if (inventoryRepository.existsByProduct_Id(productId)) {
            throw new RuntimeException(
                    "Inventory already exists for this product");
        }

        Inventory inventory = new Inventory();

        inventory.setProduct(product);
        inventory.setAvailableQuantity(quantity);
        inventory.setLowStockThreshold(5);

        Inventory savedInventory =
                inventoryRepository.save(inventory);

        // Synchronize Product stock
        product.setStockQuantity(quantity);
        productRepository.save(product);

        return savedInventory;
    }

    // 2. Get Inventory
    @Override
    public Inventory getInventory(Long productId) {

        return inventoryRepository.findByProduct_Id(productId)
                .orElseThrow(() ->
                        new RuntimeException("Inventory not found"));
    }

    // 3. Update Stock
    @Override
    public Inventory updateStock(Long productId, Integer quantity) {

        if (quantity == null || quantity < 0) {
            throw new RuntimeException(
                    "Quantity cannot be negative");
        }

        Inventory inventory = getInventory(productId);

        inventory.setAvailableQuantity(quantity);

        Inventory updatedInventory =
                inventoryRepository.save(inventory);

        // Synchronize Product stock
        syncProductStock(productId, quantity);

        return updatedInventory;
    }

    // 4. Increase Stock
    @Override
    public Inventory increaseStock(Long productId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException(
                    "Increase quantity must be greater than zero");
        }

        Inventory inventory = getInventory(productId);

        int newQuantity =
                inventory.getAvailableQuantity() + quantity;

        inventory.setAvailableQuantity(newQuantity);

        Inventory updatedInventory =
                inventoryRepository.save(inventory);

        // Synchronize Product stock
        syncProductStock(productId, newQuantity);

        return updatedInventory;
    }

    // 5. Decrease Stock
    @Override
    public Inventory decreaseStock(Long productId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException(
                    "Decrease quantity must be greater than zero");
        }

        Inventory inventory = getInventory(productId);

        if (inventory.getAvailableQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        int newQuantity =
                inventory.getAvailableQuantity() - quantity;

        inventory.setAvailableQuantity(newQuantity);

        Inventory updatedInventory =
                inventoryRepository.save(inventory);

        // Synchronize Product stock
        syncProductStock(productId, newQuantity);

        return updatedInventory;
    }

    // 6. Get Low Stock Products
    @Override
    public List<Inventory> getLowStockProducts() {

        return inventoryRepository.findAll()
                .stream()
                .filter(inventory ->
                        inventory.getAvailableQuantity()
                        <= inventory.getLowStockThreshold())
                .toList();
    }
}