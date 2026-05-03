package com.marketplace.repository;

import com.marketplace.entity.Cart;
import com.marketplace.entity.CartItem;
import com.marketplace.entity.ProductOffer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findAllByCart(Cart cart);
    CartItem findByCartAndProductOffer(Cart cart, ProductOffer productOffer);
    void deleteAllByCart(Cart cart);
}
