package com.marketplace.repository;

import com.marketplace.entity.Company;
import com.marketplace.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    Company findByName(String name);
    List<Company> findAllByOwner(User user);
    void deleteCompanyByIdAndOwner(Long id, User user);
}
