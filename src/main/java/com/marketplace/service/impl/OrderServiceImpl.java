package com.marketplace.service.impl;

import com.marketplace.dto.order.BuyNowDto;
import com.marketplace.dto.order.OrderDto;
import com.marketplace.entity.*;
import com.marketplace.mapper.OrderItemMapper;
import com.marketplace.mapper.OrderMapper;
import com.marketplace.repository.*;
import com.marketplace.service.OrderService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductOfferRepository productOfferRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;

    @Override
    public OrderDto checkout(User currentUser) {

        Cart cart = cartRepository.findByUser(currentUser);
        if (cart == null) {
            throw new IllegalStateException("Cart is empty");
        }

        List<CartItem> cartItems = cartItemRepository.findAllByCart(cart);
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        for (CartItem item : cartItems) {
            if (item.getProductOffer().getStock() < item.getQuantity()) {
                throw new IllegalStateException("Not enough stock for product");
            }
        }


        Order order = Order.builder()
                .user(currentUser)
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .totalPrice(0)
                .build();

        order = orderRepository.save(order);

        double total = 0;

        for (CartItem item : cartItems) {

            ProductOffer offer = item.getProductOffer();

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .productOffer(offer)
                    .quantity(item.getQuantity())
                    .price(offer.getPrice())
                    .build();

            orderItemRepository.save(orderItem);

            offer.setStock(offer.getStock() - item.getQuantity());

            total += orderItem.getPrice() * orderItem.getQuantity();
        }

        order.setTotalPrice(total);
        orderRepository.save(order);

        cartItemRepository.deleteAllByCart(cart);

        List<OrderItem> orderItems = orderItemRepository.findAllByOrder(order);

        OrderDto dto = orderMapper.toDto(order);
        dto.setItems(orderItemMapper.toDtoList(orderItems));

        return dto;
    }

    @Override
    public OrderDto buyNow(BuyNowDto dto, User currentUser) {

        ProductOffer offer = productOfferRepository.findById(dto.getProductOfferId())
                .orElseThrow(() -> new EntityNotFoundException("Offer not found"));

        if (offer.getStock() < dto.getQuantity()) {
            throw new IllegalStateException("Not enough stock");
        }

        Order order = Order.builder()
                .user(currentUser)
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .build();

        order = orderRepository.save(order);

        OrderItem orderItem = OrderItem.builder()
                .order(order)
                .productOffer(offer)
                .quantity(dto.getQuantity())
                .price(offer.getPrice())
                .build();

        orderItemRepository.save(orderItem);

        offer.setStock(offer.getStock() - dto.getQuantity());

        double total = orderItem.getPrice() * orderItem.getQuantity();

        order.setTotalPrice(total);
        orderRepository.save(order);

        List<OrderItem> items = List.of(orderItem);

        OrderDto response = orderMapper.toDto(order);
        response.setItems(orderItemMapper.toDtoList(items));

        return response;
    }

    @Override
    public List<OrderDto> getMyOrders(User currentUser) {

        List<Order> orders = orderRepository.findAllByUser(currentUser);

        List<OrderDto> result = new ArrayList<>();

        for (Order order : orders) {

            List<OrderItem> items = orderItemRepository.findAllByOrder(order);

            OrderDto dto = orderMapper.toDto(order);
            dto.setItems(orderItemMapper.toDtoList(items));

            result.add(dto);
        }

        return result;
    }
}
