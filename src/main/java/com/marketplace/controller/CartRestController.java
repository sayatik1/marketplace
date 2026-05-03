package com.marketplace.controller;

import com.marketplace.dto.cart.AddToCartDto;
import com.marketplace.dto.cart.CartDto;
import com.marketplace.entity.User;
import com.marketplace.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class CartRestController {

    private final CartService cartService;

    @GetMapping
    public CartDto getCart(@AuthenticationPrincipal User currentUser) {
        return cartService.getCart(currentUser);
    }

    @PostMapping("/add")
    public void addToCart(@RequestBody AddToCartDto dto,
                          @AuthenticationPrincipal User currentUser) {
        cartService.addToCart(dto, currentUser);
    }

    @DeleteMapping("/item/{id}")
    public void removeItem(@PathVariable Long id,
                           @AuthenticationPrincipal User currentUser) {
        cartService.removeItem(id, currentUser);
    }

    @DeleteMapping("/clear")
    public void clearCart(@AuthenticationPrincipal User currentUser) {
        cartService.clearCart(currentUser);
    }
}
