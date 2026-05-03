package com.marketplace.service;

import com.marketplace.dto.order.BuyNowDto;
import com.marketplace.dto.order.OrderDto;
import com.marketplace.entity.User;

import java.util.List;

public interface OrderService {

    OrderDto checkout(User currentUser);

    OrderDto buyNow(BuyNowDto dto, User currentUser);

    List<OrderDto> getMyOrders(User currentUser);
}
