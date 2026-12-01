
package com.j33.ecommerce.service;

import java.util.List;

import com.j33.ecommerce.entity.Product;

public interface ProductService {

    // 1. Add Product
    Product addProduct(Product product);

    // 2. Get All Products
    List<Product> getAllProducts();

    // 3. Get Product By ID
    Product getProductById(Long id);

    // 4. Update Product
    Product updateProduct(Long id, Product product);

    // 5. Delete Product
    void deleteProduct(Long id);

    // 6. Search Products By Name
    List<Product> searchProducts(String name);

    // 7. Get Products By Category
    List<Product> getProductsByCategory(String category);
}
