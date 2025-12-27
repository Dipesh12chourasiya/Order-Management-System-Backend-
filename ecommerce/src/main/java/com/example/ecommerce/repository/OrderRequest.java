package com.example.ecommerce.repository;

import com.example.ecommerce.model.OrderHeader;
import com.example.ecommerce.model.OrderItem;

import java.util.List;

public class OrderRequest {

    private OrderHeader order;
    private List<OrderItem> items;

    //  REQUIRED getters & setters
    public OrderHeader getOrder() {
        return order;
    }

    public void setOrder(OrderHeader order) {
        this.order = order;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}
