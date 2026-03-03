package com.barbilling.service;

import com.barbilling.dto.SalesStatsResponse;
import com.barbilling.model.*;
import com.barbilling.repository.BarOrderRepository;
import com.barbilling.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private final BarOrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(BarOrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public BarOrder createOrder(String tableNumber, List<OrderItem> requestedItems, UserRole role) {
        if (requestedItems == null || requestedItems.isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order must have items");

        List<OrderItem> finalItems = new ArrayList<>();
        int totalItems = 0;
        double totalAmount = 0;

        for (OrderItem item : requestedItems) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
            if (!product.isActive()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Inactive product: " + product.getName());
            if (item.getQuantity() <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "quantity must be > 0");
            if (product.getStockQuantity() < item.getQuantity()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient stock for " + product.getName());

            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            productRepository.save(product);

            OrderItem line = new OrderItem();
            line.setProductId(product.getId());
            line.setProductName(product.getName());
            line.setQuantity(item.getQuantity());
            line.setUnitPrice(product.getPrice());
            line.setLineTotal(product.getPrice() * item.getQuantity());

            finalItems.add(line);
            totalItems += line.getQuantity();
            totalAmount += line.getLineTotal();
        }

        BarOrder order = new BarOrder();
        order.setTableNumber(tableNumber);
        order.setCreatedByRole(role);
        order.setCreatedAt(LocalDateTime.now());
        order.setItems(finalItems);
        order.setTotalItems(totalItems);
        order.setTotalAmount(totalAmount);
        return orderRepository.save(order);
    }

    public List<BarOrder> getAllOrders() { return orderRepository.findAll(); }

    public SalesStatsResponse stats(String range) {
        LocalDateTime end = LocalDateTime.now();
        LocalDateTime start = "weekly".equalsIgnoreCase(range) ? end.minusWeeks(1) : end.minusMonths(1);
        List<BarOrder> orders = orderRepository.findByCreatedAtBetween(start, end);

        SalesStatsResponse resp = new SalesStatsResponse();
        resp.setOrderCount(orders.size());
        int items = 0;
        double revenue = 0;

        for (BarOrder o : orders) {
            items += o.getTotalItems();
            revenue += o.getTotalAmount();
            if (o.getItems() != null) {
                for (OrderItem i : o.getItems()) {
                    resp.getProductUnitsSold().merge(i.getProductName(), i.getQuantity(), Integer::sum);
                }
            }
        }
        resp.setItemsSold(items);
        resp.setRevenue(revenue);
        return resp;
    }

    public String statsCsv(String range) {
        SalesStatsResponse s = stats(range);
        StringBuilder sb = new StringBuilder("range,orderCount,itemsSold,revenue\n");
        sb.append(range).append(",").append(s.getOrderCount()).append(",").append(s.getItemsSold()).append(",").append(s.getRevenue()).append("\n\n");
        sb.append("product,unitsSold\n");
        s.getProductUnitsSold().forEach((p,u)->sb.append(p).append(",").append(u).append("\n"));
        return sb.toString();
    }
}
