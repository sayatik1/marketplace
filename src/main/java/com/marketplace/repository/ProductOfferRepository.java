package com.marketplace.repository;

import com.marketplace.entity.Company;
import com.marketplace.entity.Product;
import com.marketplace.entity.ProductOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ProductOfferRepository extends JpaRepository<ProductOffer, Long>{

    boolean existsByProductAndCompany(Product product, Company company);

    List<ProductOffer> findAllByProductId(Long productId);

    List<ProductOffer> findAllByCompanyIn(List<Company> companies);
}
