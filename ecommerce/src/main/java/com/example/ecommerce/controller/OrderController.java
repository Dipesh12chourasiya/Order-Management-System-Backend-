package com.example.ecommerce.controller;

import com.example.ecommerce.model.OrderHeader;
import com.example.ecommerce.model.OrderItem;
import com.example.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    //  CREATE ORDER
    @PostMapping
    public ResponseEntity<OrderHeader> createOrder(@RequestBody OrderHeader order) {
        OrderHeader savedOrder = service.createOrder(order);
        return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
    }

    //  GET ORDER
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderHeader> getOrder(@PathVariable Integer orderId) {
        return service.getOrder(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  UPDATE ORDER
    @PutMapping("/{orderId}")
    public ResponseEntity<OrderHeader> updateOrder(
            @PathVariable Integer orderId,
            @RequestBody OrderHeader updatedOrder) {

        return service.updateOrder(orderId, updatedOrder)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE ORDER
//    204 No Content → successful delete, no response body
    @DeleteMapping("/{orderId}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Integer orderId) {
        service.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    // ADD ORDER ITEM
    @PostMapping("/{orderId}/items")
    public ResponseEntity<?> addOrderItem(@PathVariable Integer orderId,
                                          @RequestBody OrderItem item) {
        OrderItem savedItem = service.addOrderItem(orderId, item);
        return ResponseEntity.ok(savedItem);
    }


    //  UPDATE ORDER ITEM
    @PutMapping("/{orderId}/items/{orderItemSeqId}")
    public ResponseEntity<OrderItem> updateOrderItem(
            @PathVariable Integer orderId,
            @PathVariable Integer orderItemSeqId,
            @RequestBody OrderItem updatedItem) {

        return service.updateOrderItem(orderId, orderItemSeqId, updatedItem)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  DELETE ORDER ITEM
    @DeleteMapping("/{orderId}/items/{orderItemSeqId}")
    public ResponseEntity<Void> deleteOrderItem(
            @PathVariable Integer orderId,
            @PathVariable Integer orderItemSeqId) {

        service.deleteOrderItem(orderId, orderItemSeqId);
        return ResponseEntity.noContent().build();
    }
}
