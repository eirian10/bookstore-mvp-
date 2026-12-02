package com.bookstore.order;

import org.salespointframework.order.Order;
import org.salespointframework.order.OrderManagement;
import org.salespointframework.order.OrderStatus;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderManagement<Order> orderManagement;

    public OrderService(OrderManagement<Order> orderManagement) {
        this.orderManagement = orderManagement;
    }

    public Streamable<Order> findCompletedOrders() {
        return orderManagement.findBy(OrderStatus.COMPLETED);
    }

    public void cancelOrder(Order order) {
        orderManagement.cancelOrder(order, "Hủy bởi quản trị viên");
    }
}