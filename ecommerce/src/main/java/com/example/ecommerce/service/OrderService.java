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

    //  CREATE ORDER
    public OrderHeader createOrder(OrderHeader order) {
        List<OrderItem> items = order.getItems();
        if (items != null) {
            for (OrderItem item : items) {
                item.setOrderHeader(order);
            }
        }
        return orderRepo.save(order);
    }

    //  GET ORDER
    public Optional<OrderHeader> getOrder(Integer id) {
        return orderRepo.findById(id);
    }

    //  UPDATE ORDER
    public Optional<OrderHeader> updateOrder(Integer orderId, OrderHeader updatedOrder) {
        return orderRepo.findById(orderId).map(order -> {
            order.setOrderDate(updatedOrder.getOrderDate());
            order.setShippingContactMechId(updatedOrder.getShippingContactMechId());
            order.setBillingContactMechId(updatedOrder.getBillingContactMechId());
            order.setCustomerId(updatedOrder.getCustomerId());
            return orderRepo.save(order);
        });
    }

    //  DELETE ORDER
    public void deleteOrder(Integer id) {
        orderRepo.deleteById(id);
    }

    //  ADD ORDER ITEM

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


    //  UPDATE ORDER ITEM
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

    //  DELETE ORDER ITEM
    public void deleteOrderItem(Integer orderId, Integer orderItemSeqId) {
        orderRepo.findById(orderId).ifPresent(order -> {
            order.getItems().removeIf(item -> item.getOrderItemSeqId().equals(orderItemSeqId));
            orderRepo.save(order);
        });
    }
}
