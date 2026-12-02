package com.bookstore.order;

import org.salespointframework.order.Cart;
import org.salespointframework.order.Order;
import org.salespointframework.order.OrderManagement;
import org.salespointframework.payment.Cash;
import org.salespointframework.useraccount.UserAccount;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final OrderManagement<Order> orderManagement;

    public CheckoutService(OrderManagement<Order> orderManagement) {
        this.orderManagement = orderManagement;
    }

    public Order checkout(Cart cart, UserAccount userAccount) {
        Order order = new Order(userAccount.getId(), Cash.CASH);
        cart.addItemsTo(order);
        orderManagement.payOrder(order);      // Phát OrderPaid -> Accountancy tự ghi doanh thu
        orderManagement.completeOrder(order); // Phát OrderCompleted -> UniqueInventory tự trừ kho
        cart.clear();
        return order;
    }
}