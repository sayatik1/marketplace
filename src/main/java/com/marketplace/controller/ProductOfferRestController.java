package com.marketplace.controller;

import com.marketplace.dto.productOffer.CreateOfferDto;
import com.marketplace.dto.productOffer.ProductOfferDto;
import com.marketplace.dto.productOffer.UpdateOfferDto;
import com.marketplace.entity.User;
import com.marketplace.service.ProductOfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/offers")
@RequiredArgsConstructor
public class ProductOfferRestController {

    private final ProductOfferService productOfferService;

    @PostMapping
    @PreAuthorize("hasRole('SELLER')")
    public ProductOfferDto createOffer(@RequestBody CreateOfferDto dto,
                                       @AuthenticationPrincipal User currentUser) {
        return productOfferService.createOffer(dto, currentUser);
    }

    @GetMapping("/product/{productId}")
    public List<ProductOfferDto> getOffersByProduct(@PathVariable Long productId){
        return productOfferService.getOffersByProduct(productId);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('SELLER')")
    public List<ProductOfferDto> getMyOffers(@AuthenticationPrincipal User currentUser){
        return productOfferService.getMyOffers(currentUser);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER')")
    public ProductOfferDto updateOffer(@PathVariable Long id,
                                       @RequestBody UpdateOfferDto dto,
                                       @AuthenticationPrincipal User currentUser) {
        return productOfferService.updateOffer(id, dto, currentUser);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SELLER')")
    public void deleteOffer(@PathVariable Long id,
                            @AuthenticationPrincipal User currentUser) {
        productOfferService.deleteOffer(id, currentUser);
    }
}
