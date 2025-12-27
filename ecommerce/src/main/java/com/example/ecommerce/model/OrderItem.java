package com.example.ecommerce.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "order_item")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderItemSeqId;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @JsonBackReference
    private OrderHeader orderHeader;

    private Integer productId;
    private Integer quantity;
    private String status;

    // Getters & Setters
    public Integer getOrderItemSeqId() { return orderItemSeqId; }
    public void setOrderItemSeqId(Integer orderItemSeqId) { this.orderItemSeqId = orderItemSeqId; }

    public OrderHeader getOrderHeader() { return orderHeader; }
    public void setOrderHeader(OrderHeader orderHeader) { this.orderHeader = orderHeader; }

    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
