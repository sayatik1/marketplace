package com.marketplace.service.impl;

import com.marketplace.dto.productOffer.CreateOfferDto;
import com.marketplace.dto.productOffer.ProductOfferDto;
import com.marketplace.dto.productOffer.UpdateOfferDto;
import com.marketplace.entity.Company;
import com.marketplace.entity.Product;
import com.marketplace.entity.ProductOffer;
import com.marketplace.entity.User;
import com.marketplace.mapper.ProductOfferMapper;
import com.marketplace.repository.CompanyRepository;
import com.marketplace.repository.ProductOfferRepository;
import com.marketplace.repository.ProductRepository;
import com.marketplace.service.ProductOfferService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductOfferServiceImpl implements ProductOfferService {
    private final ProductRepository productRepository;
    private final CompanyRepository companyRepository;
    private final ProductOfferRepository productOfferRepository;
    private final ProductOfferMapper productOfferMapper;

    public ProductOfferServiceImpl(ProductRepository productRepository, CompanyRepository companyRepository, ProductOfferRepository productOfferRepository, ProductOfferMapper productOfferMapper) {
        this.productRepository = productRepository;
        this.companyRepository = companyRepository;
        this.productOfferRepository = productOfferRepository;
        this.productOfferMapper = productOfferMapper;
    }

    @Override
    public ProductOfferDto createOffer(CreateOfferDto dto, User currentUser) {

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));

        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new EntityNotFoundException("Company not found"));

        if (!company.getOwner().getId().equals(currentUser.getId())) {
            throw new IllegalStateException("You are not the owner of this company");
        }

        if (productOfferRepository.existsByProductAndCompany(product, company)) {
            throw new IllegalStateException("Offer already exists");
        }

        if (dto.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be > 0");
        }

        if (dto.getStock() < 0) {
            throw new IllegalArgumentException("Stock must be >= 0");
        }

        ProductOffer offer = new ProductOffer();
        offer.setProduct(product);
        offer.setCompany(company);
        offer.setPrice(dto.getPrice());
        offer.setStock(dto.getStock());

        return productOfferMapper.toDto(productOfferRepository.save(offer));
    }

    @Override
    public List<ProductOfferDto> getOffersByProduct(Long productId) {

        List<ProductOffer> offers = productOfferRepository.findAllByProductId(productId);

        List<ProductOffer> filtered = new ArrayList<>();
        for (ProductOffer o : offers) {
            if (o.getStock() > 0) {
                filtered.add(o);
            }
        }

        filtered.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));

        List<ProductOfferDto> result = new ArrayList<>();
        for (ProductOffer o : filtered) {
            result.add(productOfferMapper.toDto(o));
        }

        return result;
    }

    @Override
    public List<ProductOfferDto> getMyOffers(User currentUser) {

        List<Company> companies = companyRepository.findAllByOwner(currentUser);

        List<ProductOffer> offers = productOfferRepository.findAllByCompanyIn(companies);

        return productOfferMapper.toDtoList(offers);
    }

    @Override
    public ProductOfferDto updateOffer(Long offerId, UpdateOfferDto dto, User currentUser) {

        ProductOffer offer = productOfferRepository.findById(offerId)
                .orElseThrow(() -> new EntityNotFoundException("Offer not found"));

        if (!offer.getCompany().getOwner().getId().equals(currentUser.getId())) {
            throw new IllegalStateException("You are not the owner of this offer");
        }

        if (dto.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be > 0");
        }

        if (dto.getStock() < 0) {
            throw new IllegalArgumentException("Stock must be >= 0");
        }

        offer.setPrice(dto.getPrice());
        offer.setStock(dto.getStock());

        return productOfferMapper.toDto(productOfferRepository.save(offer));
    }

    @Override
    public void deleteOffer(Long offerId, User currentUser) {

        ProductOffer offer = productOfferRepository.findById(offerId)
                .orElseThrow(() -> new EntityNotFoundException("Offer not found"));

        if (!offer.getCompany().getOwner().getId().equals(currentUser.getId())) {
            throw new IllegalStateException("You are not the owner of this offer");
        }

        productOfferRepository.delete(offer);
    }
}
