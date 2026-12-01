package com.j33.ecommerce.dto;
import java.time.LocalDateTime;
import java.util.List;
import com.j33.ecommerce.entity.Cart;
import com.j33.ecommerce.entity.CartItem;
public record CartResponse(Long id,Long userId,List<Item> items,LocalDateTime createdAt){
 public record Item(Long id,Long productId,String productName,Double price,Integer quantity) {
  public static Item from(CartItem i){return new Item(i.getId(),i.getProduct().getId(),i.getProduct().getName(),i.getProduct().getPrice(),i.getQuantity());}
 }
 public static CartResponse from(Cart cart){return new CartResponse(cart.getId(),cart.getUser().getId(),cart.getItems().stream().map(Item::from).toList(),cart.getCreatedAt());}
}
