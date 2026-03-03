package com.barbilling.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document("orders")
public class BarOrder {
    @Id
    private String id;
    private String tableNumber;
    private UserRole createdByRole;
    private LocalDateTime createdAt;
    private List<OrderItem> items = new ArrayList<>();
    private int totalItems;
    private double totalAmount;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTableNumber() { return tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }
    public UserRole getCreatedByRole() { return createdByRole; }
    public void setCreatedByRole(UserRole createdByRole) { this.createdByRole = createdByRole; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
    public int getTotalItems() { return totalItems; }
    public void setTotalItems(int totalItems) { this.totalItems = totalItems; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
