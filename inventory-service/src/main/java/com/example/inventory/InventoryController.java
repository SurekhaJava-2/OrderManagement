package com.example.inventory;
import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/inventory") public class InventoryController {private final InventoryRepository repo; public InventoryController(InventoryRepository repo){this.repo=repo;}
 @GetMapping("/{productId}") public InventoryItem get(@PathVariable Long productId){return repo.findByProductId(productId).orElseThrow(()->new IllegalArgumentException("Inventory not found"));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public InventoryItem create(@RequestBody InventoryItem item){return repo.save(item);}
 @PutMapping("/{productId}/stock") public InventoryItem update(@PathVariable Long productId,@RequestParam int quantity){if(quantity<0)throw new IllegalArgumentException("Quantity cannot be negative");InventoryItem item=get(productId);item.setQuantity(quantity);return repo.save(item);}
 @PostMapping("/{productId}/reserve") public InventoryItem reserve(@PathVariable Long productId,@RequestParam int quantity){if(quantity<=0)throw new IllegalArgumentException("Quantity must be positive");InventoryItem item=get(productId);if(item.getQuantity()<quantity)throw new IllegalStateException("Insufficient stock");item.setQuantity(item.getQuantity()-quantity);return repo.save(item);}
}
