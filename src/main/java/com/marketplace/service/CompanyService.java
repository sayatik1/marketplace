package com.marketplace.service;

import com.marketplace.dto.company.CompanyRequestDto;
import com.marketplace.dto.company.CompanyResponseDto;
import com.marketplace.entity.User;

import java.util.List;

public interface CompanyService {
    CompanyResponseDto createCompany(CompanyRequestDto dto, User currentUser);
    List<CompanyResponseDto> getMyCompanies(User currentUser);
    CompanyResponseDto updateCompany(Long companyId, CompanyRequestDto dto, User currentUser);
    void deleteCompany(Long companyId, User currentUser);
    List<CompanyResponseDto> getAllCompanies();
    CompanyResponseDto getCompanyById(Long companyId);
}
