package com.marketplace.mapper;

import com.marketplace.dto.productOffer.ProductOfferDto;
import com.marketplace.entity.ProductOffer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductOfferMapper {

    @Mapping(source = "product.id", target = "productId")
    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "company.name", target = "companyName")
    ProductOfferDto toDto(ProductOffer offer);

    List<ProductOfferDto> toDtoList(List<ProductOffer> offers);
}
