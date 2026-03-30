package com.hutech.bookstore.services;

import com.hutech.bookstore.models.*;
import com.hutech.bookstore.repositories.OrderDetailRepository;
import com.hutech.bookstore.repositories.OrderRepository;
import com.hutech.bookstore.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CartService cartService;

    @Transactional // Đảm bảo nếu có lỗi thì toàn bộ quá trình sẽ bị hủy (Rollback)
    public void saveOrder(Order order) {
        // 1. Lưu Hóa đơn (Order) trước để lấy ID
        Order savedOrder = orderRepository.save(order);

        // 2. Duyệt qua từng sản phẩm trong giỏ hàng để lưu vào Chi tiết hóa đơn (OrderDetail)
        List<CartItem> cartItems = cartService.getCartItems();
        for (CartItem item : cartItems) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(savedOrder);
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getPrice());
            
            // Tìm đối tượng Book từ DB để liên kết
            Book book = bookRepository.findById(item.getBookId()).orElse(null);
            detail.setBook(book);

            orderDetailRepository.save(detail);
        }

        // 3. Xóa sạch giỏ hàng sau khi đã lưu thành công
        cartService.clearCart();
    }
}