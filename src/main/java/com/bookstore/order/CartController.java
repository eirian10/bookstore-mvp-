package com.bookstore.order;

import com.bookstore.catalog.Book;
import org.salespointframework.order.Cart;
import org.salespointframework.useraccount.UserAccount;
import org.salespointframework.useraccount.web.LoggedIn;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@SessionAttributes("cart")
public class CartController {

    private final CartService cartService;
    private final CheckoutService checkoutService;

    public CartController(CartService cartService, CheckoutService checkoutService) {
        this.cartService = cartService;
        this.checkoutService = checkoutService;
    }

    @ModelAttribute("cart")
    public Cart initializeCart() {
        return new Cart();
    }

    @PostMapping("/cart")
    public String addBook(@RequestParam("pid") Book book,
                          @RequestParam("number") int number,
                          @ModelAttribute Cart cart) {
        cartService.addBook(cart, book, number);
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove")
    public String removeItem(@RequestParam("itemId") String itemId, @ModelAttribute Cart cart) {
        cartService.removeItem(cart, itemId);
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String viewCart() {
        return "cart";
    }

    @PostMapping("/checkout")
    public String checkout(@ModelAttribute Cart cart,
                           @LoggedIn Optional<UserAccount> userAccount,
                           RedirectAttributes redirectAttributes) {
        return userAccount.map(account -> {
            try {
                checkoutService.checkout(cart, account);
                redirectAttributes.addFlashAttribute("message", "Thanh toán thành công! Kho hàng và doanh thu đã được cập nhật.");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Không đủ hàng tồn kho để hoàn tất đơn hàng.");
            }
            return "redirect:/books";
        }).orElse("redirect:/login");
    }
}