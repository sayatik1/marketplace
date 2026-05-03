package com.marketplace.repository;

import com.marketplace.entity.Cart;
import com.marketplace.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUser(User user);
}
