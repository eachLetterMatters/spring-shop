package com.example.spring_shop.service.cart;

import com.example.spring_shop.model.CartItem;

public interface ICartItemService {
    void addItemToCart(Long cartId, Long productId, int quantity);
    void removeItemFromCart(Long cartId, Long productid);
    void updateItemQuantity(Long cartId, Long productId, int quantity);
}
