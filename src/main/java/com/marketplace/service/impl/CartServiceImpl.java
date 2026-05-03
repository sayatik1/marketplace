package com.marketplace.service.impl;

import com.marketplace.dto.cart.AddToCartDto;
import com.marketplace.dto.cart.CartDto;
import com.marketplace.dto.cart.CartItemDto;
import com.marketplace.entity.Cart;
import com.marketplace.entity.CartItem;
import com.marketplace.entity.ProductOffer;
import com.marketplace.entity.User;
import com.marketplace.mapper.CartItemMapper;
import com.marketplace.repository.CartItemRepository;
import com.marketplace.repository.CartRepository;
import com.marketplace.repository.ProductOfferRepository;
import com.marketplace.service.CartService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductOfferRepository productOfferRepository;
    private final CartItemMapper cartItemMapper;


    @Override
    public CartDto getCart(User currentUser) {

        Cart cart = cartRepository.findByUser(currentUser);

        if (cart == null) {
            return CartDto.builder()
                    .items(new ArrayList<>())
                    .totalPrice(0)
                    .build();
        }

        List<CartItem> items = cartItemRepository.findAllByCart(cart);

        List<CartItemDto> itemDtos = cartItemMapper.toDtoList(items);

        double total = 0;
        for (CartItemDto dto : itemDtos) {
            total += dto.getTotalPrice();
        }

        return CartDto.builder()
                .id(cart.getId())
                .items(itemDtos)
                .totalPrice(total)
                .build();
    }

    @Override
    public void addToCart(AddToCartDto dto, User currentUser) {

        Cart cart = cartRepository.findByUser(currentUser);

        if (cart == null) {
            cart = Cart.builder()
                    .user(currentUser)
                    .build();
            cart = cartRepository.save(cart);
        }

        ProductOffer offer = productOfferRepository.findById(dto.getProductOfferId())
                .orElseThrow(() -> new EntityNotFoundException("Offer not found"));

        if (offer.getStock() <= 0) {
            throw new IllegalStateException("Product out of stock");
        }

        CartItem existingItem = cartItemRepository
                .findByCartAndProductOffer(cart, offer);

        if (existingItem != null) {

            int newQuantity = existingItem.getQuantity() + dto.getQuantity();

            if (newQuantity > offer.getStock()) {
                throw new IllegalStateException("Not enough stock");
            }

            existingItem.setQuantity(newQuantity);
            cartItemRepository.save(existingItem);

        } else {

            if (dto.getQuantity() > offer.getStock()) {
                throw new IllegalStateException("Not enough stock");
            }

            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .productOffer(offer)
                    .quantity(dto.getQuantity())
                    .build();

            cartItemRepository.save(newItem);
        }
    }

    @Override
    public void removeItem(Long cartItemId, User currentUser) {

        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new EntityNotFoundException("Cart item not found"));

        if (!item.getCart().getUser().getId().equals(currentUser.getId())) {
            throw new IllegalStateException("You are not the owner");
        }

        cartItemRepository.delete(item);
    }

    @Override
    public void clearCart(User currentUser) {

        Cart cart = cartRepository.findByUser(currentUser);

        if (cart == null) {
            return;
        }

        cartItemRepository.deleteAllByCart(cart);
    }
}
