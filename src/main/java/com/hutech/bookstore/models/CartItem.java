package com.hutech.bookstore.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {
    private Long bookId;
    private String title;
    private Double price;
    private int quantity;

    // Tính thành tiền của 1 sản phẩm (Giá x Số lượng)
    public Double getSubTotal() {
        return price * quantity;
    }
}