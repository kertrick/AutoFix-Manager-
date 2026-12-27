package com.autofix.controller;

import com.autofix.dto.CreateOrderItemRequest;
import com.autofix.dto.OrderItemResponse;
import com.autofix.dto.OrderSummaryResponse;
import com.autofix.model.OrderItem;
import com.autofix.service.OrderItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders/{orderId}/items")
public class OrderItemController {

    private OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @PostMapping
    public ResponseEntity<OrderItemResponse> addItem(@PathVariable Long orderId, @Valid @RequestBody CreateOrderItemRequest request) {
        OrderItemResponse item = orderItemService.addItem(orderId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @GetMapping
    public List<OrderItemResponse> getItems(@PathVariable Long orderId) {
        return orderItemService.getItems(orderId);
    }

    @PutMapping("/{itemId}")
    public OrderItemResponse updateItem(@PathVariable Long orderId, @PathVariable Long itemId, @Valid @RequestBody CreateOrderItemRequest request) {
        return orderItemService.updateItem(orderId, itemId, request);
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long orderId, @PathVariable Long itemId) {
        orderItemService.deleteItem(orderId, itemId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/summary")
    public OrderSummaryResponse summaryItems(@PathVariable Long orderId) {
        return orderItemService.getSummary(orderId);
    }
}
