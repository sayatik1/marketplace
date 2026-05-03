package com.marketplace.service;

import com.marketplace.dto.cart.AddToCartDto;
import com.marketplace.dto.cart.CartDto;
import com.marketplace.entity.User;

public interface CartService {

    CartDto getCart(User currentUser);

    void addToCart(AddToCartDto dto, User currentUser);

    void removeItem(Long cartItemId, User currentUser);

    void clearCart(User currentUser);
}
