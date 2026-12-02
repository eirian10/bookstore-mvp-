package com.bookstore.order;

import com.bookstore.report.ReportService;
import org.salespointframework.order.Order;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/orders")
public class OrderController {

    private final OrderService orderService;
    private final ReportService reportService;

    public OrderController(OrderService orderService, ReportService reportService) {
        this.orderService = orderService;
        this.reportService = reportService;
    }

    @GetMapping
    public String orders(Model model) {
        model.addAttribute("orders", orderService.findCompletedOrders());
        model.addAttribute("entries", reportService.findPaymentEntries());
        model.addAttribute("totalRevenue", reportService.getTotalRevenue());
        return "admin/orders";
    }

    @PostMapping("/cancel/{order}")
    public String cancelOrder(@PathVariable Order order) {
        orderService.cancelOrder(order);
        return "redirect:/admin/orders";
    }
}