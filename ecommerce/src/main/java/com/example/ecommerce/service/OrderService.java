package com.example.ecommerce.service;

import com.example.ecommerce.model.OrderHeader;
import com.example.ecommerce.model.OrderItem;
import com.example.ecommerce.repository.OrderHeaderRepository;
import com.example.ecommerce.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderHeaderRepository orderRepo;

    // 1. CREATE ORDER
//    New Order or Order Items database me save karta hai

//    INSERT INTO order_header (order_date, customer_id, shipping_contact_mech_id, billing_contact_mech_id)
//    VALUES (?, ?, ?, ?);
//
//    INSERT INTO order_item (order_id, product_id, quantity, status)
//    VALUES (?, ?, ?, ?);
    public OrderHeader createOrder(OrderHeader order) {
        List<OrderItem> items = order.getItems();
        if (items != null) {
            for (OrderItem item : items) {
                item.setOrderHeader(order);
            }
        }
        return orderRepo.save(order);
    }

    // 2. GET ORDER
//    Order ko order_id se fetch karta hai

//    SELECT * FROM order_header WHERE order_id = ?;
//    SELECT * FROM order_item WHERE order_id = ?;
    public Optional<OrderHeader> getOrder(Integer id) {
        return orderRepo.findById(id);
    }

    // 3. UPDATE ORDER
//    Order ka date / customer / address update karta hai

//    UPDATE order_header
//    SET order_date = ?, shipping_contact_mech_id = ?, billing_contact_mech_id = ?, customer_id = ?
//    WHERE order_id = ?;

    public Optional<OrderHeader> updateOrder(Integer orderId, OrderHeader updatedOrder) {
        return orderRepo.findById(orderId).map(order -> {
            order.setOrderDate(updatedOrder.getOrderDate());
            order.setShippingContactMechId(updatedOrder.getShippingContactMechId());
            order.setBillingContactMechId(updatedOrder.getBillingContactMechId());
            order.setCustomerId(updatedOrder.getCustomerId());
            return orderRepo.save(order);
        });
    }

    // 4. DELETE ORDER
//    Pure order ko delete karta hai id se

//    DELETE FROM order_item WHERE order_id = ?;
//    DELETE FROM order_header WHERE order_id = ?;

    public void deleteOrder(Integer id) {
        orderRepo.deleteById(id);
    }

    // 5. ADD ORDER ITEM
//    Existing order me naya product add karta hai

//    INSERT INTO order_item (order_id, product_id, quantity, status)
//    VALUES (?, ?, ?, ?);
    @Autowired
    private OrderItemRepository itemRepo;
    public OrderItem addOrderItem(Integer orderId, OrderItem item) {
        OrderHeader order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with id " + orderId));

        // Link item to order
        item.setOrderHeader(order);
        order.getItems().add(item);

        // Save only the item (it will also update order because of cascade)
        return itemRepo.save(item);
    }


    // 6. UPDATE ORDER ITEM
//    Specific order item ka quantity / product / status update
//    UPDATE order_item
//    SET product_id = ?, quantity = ?, status = ?
//    WHERE order_item_seq_id = ?;
    public Optional<OrderItem> updateOrderItem(Integer orderId, Integer orderItemSeqId, OrderItem updatedItem) {
        return orderRepo.findById(orderId).map(order -> {
            return order.getItems().stream()
                    .filter(item -> item.getOrderItemSeqId().equals(orderItemSeqId))
                    .findFirst()
                    .map(item -> {
                        item.setProductId(updatedItem.getProductId());
                        item.setQuantity(updatedItem.getQuantity());
                        item.setStatus(updatedItem.getStatus());
                        orderRepo.save(order);
                        return item;
                    });
        }).orElse(Optional.empty());
    }

    // 7. DELETE ORDER ITEM
//    Order ke andar se ek product remove
//    DELETE FROM order_item WHERE order_item_seq_id = ?;
    public void deleteOrderItem(Integer orderId, Integer orderItemSeqId) {
        orderRepo.findById(orderId).ifPresent(order -> {
            order.getItems().removeIf(item -> item.getOrderItemSeqId().equals(orderItemSeqId));
            orderRepo.save(order);
        });
    }
}
