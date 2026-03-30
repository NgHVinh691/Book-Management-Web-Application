package com.hutech.bookstore.controllers;

import com.hutech.bookstore.services.CartService;
import com.hutech.bookstore.models.Order;
import com.hutech.bookstore.services.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    // Xem giỏ hàng
    @GetMapping
    public String showCart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        return "cart/cart-index";
    }

    // Thêm vào giỏ
    @PostMapping("/add")
    public String addToCart(@RequestParam("bookId") Long bookId, @RequestParam("quantity") int quantity) {
        cartService.addToCart(bookId, quantity);
        return "redirect:/cart";
    }

    // Xóa khỏi giỏ
    @GetMapping("/remove/{bookId}")
    public String removeFromCart(@PathVariable("bookId") Long bookId) {
        cartService.removeFromCart(bookId);
        return "redirect:/cart";
    }

    // Thanh toán (Tạm thời là xóa sạch giỏ hàng và báo thành công)
    // Hiển thị Form điền thông tin giao hàng
    @GetMapping("/checkout")
    public String showCheckoutForm(Model model) {
        if (cartService.getCartItems().isEmpty()) {
            return "redirect:/cart"; // Giỏ trống thì không cho thanh toán
        }
        model.addAttribute("order", new Order());
        return "cart/checkout";
    }

    // Xử lý khi bấm nút "Xác nhận đặt hàng"
    @PostMapping("/checkout")
    public String processCheckout(@ModelAttribute("order") Order order) {
        orderService.saveOrder(order);
        return "redirect:/cart/order-success";
    }

    @GetMapping("/order-success")
    public String orderSuccess() {
        return "cart/order-success";
    }
}