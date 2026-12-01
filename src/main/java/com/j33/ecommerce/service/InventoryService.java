
package com.j33.ecommerce.service;

import java.util.List;

import com.j33.ecommerce.entity.Inventory;

public interface InventoryService {

    Inventory addInventory(Long productId, Integer quantity);

    Inventory getInventory(Long productId);

    Inventory updateStock(Long productId, Integer quantity);

    Inventory increaseStock(Long productId, Integer quantity);

    Inventory decreaseStock(Long productId, Integer quantity);

    List<Inventory> getLowStockProducts();

}
