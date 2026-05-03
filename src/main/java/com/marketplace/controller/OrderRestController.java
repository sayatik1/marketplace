package com.marketplace.controller;

import com.marketplace.dto.order.BuyNowDto;
import com.marketplace.dto.order.OrderDto;
import com.marketplace.entity.User;
import com.marketplace.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderRestController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    @PreAuthorize("hasAnyRole('USER','SELLER','ADMIN')")
    public OrderDto checkout(@AuthenticationPrincipal User currentUser) {
        return orderService.checkout(currentUser);
    }

    @PostMapping("/buy-now")
    @PreAuthorize("hasAnyRole('USER','SELLER','ADMIN')")
    public OrderDto buyNow(@RequestBody BuyNowDto dto,
                           @AuthenticationPrincipal User currentUser) {
        return orderService.buyNow(dto, currentUser);
    }

    @GetMapping("/my")
    @PreAuthorize("isAuthenticated()")
    public List<OrderDto> getMyOrders(@AuthenticationPrincipal User currentUser) {
        return orderService.getMyOrders(currentUser);
    }
}
