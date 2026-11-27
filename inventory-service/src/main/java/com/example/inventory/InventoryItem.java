package com.example.inventory; import jakarta.persistence.*;
@Entity public class InventoryItem {@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private Long productId; private int quantity;
 public InventoryItem(){} public InventoryItem(Long productId,int quantity){this.productId=productId;this.quantity=quantity;} public Long getId(){return id;} public Long getProductId(){return productId;} public int getQuantity(){return quantity;} public void setProductId(Long v){productId=v;} public void setQuantity(int v){quantity=v;}}
