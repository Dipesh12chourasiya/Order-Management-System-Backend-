package com.example.ecommerce.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "order_header")
public class OrderHeader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    private LocalDate orderDate;

    private Integer customerId;

    @Column(nullable = false)
    private Integer shippingContactMechId;

    @Column(nullable = false)
    private Integer billingContactMechId;

    // Bidirectional mapping with JSON handling
    @OneToMany(mappedBy = "orderHeader", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<OrderItem> items = new ArrayList<>();

    // Getters & Setters
    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public Integer getShippingContactMechId() { return shippingContactMechId; }
    public void setShippingContactMechId(Integer shippingContactMechId) { this.shippingContactMechId = shippingContactMechId; }

    public Integer getBillingContactMechId() { return billingContactMechId; }
    public void setBillingContactMechId(Integer billingContactMechId) { this.billingContactMechId = billingContactMechId; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    // Helper methods
    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrderHeader(this);
    }

    public void removeItem(OrderItem item) {
        items.remove(item);
        item.setOrderHeader(null);
    }
}
