package com.barbilling.dto;

import java.util.HashMap;
import java.util.Map;

public class SalesStatsResponse {
    private long orderCount;
    private int itemsSold;
    private double revenue;
    private Map<String,Integer> productUnitsSold = new HashMap<>();

    public long getOrderCount() { return orderCount; }
    public void setOrderCount(long orderCount) { this.orderCount = orderCount; }
    public int getItemsSold() { return itemsSold; }
    public void setItemsSold(int itemsSold) { this.itemsSold = itemsSold; }
    public double getRevenue() { return revenue; }
    public void setRevenue(double revenue) { this.revenue = revenue; }
    public Map<String, Integer> getProductUnitsSold() { return productUnitsSold; }
    public void setProductUnitsSold(Map<String, Integer> productUnitsSold) { this.productUnitsSold = productUnitsSold; }
}
