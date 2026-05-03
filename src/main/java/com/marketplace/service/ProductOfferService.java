package com.marketplace.service;

import com.marketplace.dto.productOffer.CreateOfferDto;
import com.marketplace.dto.productOffer.ProductOfferDto;
import com.marketplace.dto.productOffer.UpdateOfferDto;
import com.marketplace.entity.User;

import java.util.List;

public interface ProductOfferService {
    ProductOfferDto createOffer(CreateOfferDto dto, User currentUser);
    List<ProductOfferDto> getOffersByProduct(Long productId);
    List<ProductOfferDto> getMyOffers(User currentUser);
    ProductOfferDto updateOffer(Long offerId, UpdateOfferDto dto, User currentUser);
    void deleteOffer(Long offerId, User currentUser);
}
