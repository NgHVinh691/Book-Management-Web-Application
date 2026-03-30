package com.hutech.bookstore.services;

import com.hutech.bookstore.models.Book;
import com.hutech.bookstore.models.CartItem;
import com.hutech.bookstore.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
public class CartService {
    private List<CartItem> cartItems = new ArrayList<>();

    @Autowired
    private BookRepository bookRepository;

    // Thêm sản phẩm vào giỏ
    public void addToCart(Long bookId, int quantity) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sách."));
        
        // Nếu sách đã có trong giỏ, chỉ cộng thêm số lượng
        for (CartItem item : cartItems) {
            if (item.getBookId().equals(bookId)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        // Nếu chưa có, thêm mới vào giỏ
        cartItems.add(new CartItem(bookId, book.getTitle(), book.getPrice(), quantity));
    }

    // Lấy danh sách giỏ hàng
    public List<CartItem> getCartItems() {
        return cartItems;
    }

    // Xóa sản phẩm khỏi giỏ
    public void removeFromCart(Long bookId) {
        cartItems.removeIf(item -> item.getBookId().equals(bookId));
    }

    // Xóa sạch giỏ hàng (Dùng khi thanh toán xong)
    public void clearCart() {
        cartItems.clear();
    }

    // Tính tổng tiền giỏ hàng
    public double getTotalPrice() {
        return cartItems.stream().mapToDouble(CartItem::getSubTotal).sum();
    }
}