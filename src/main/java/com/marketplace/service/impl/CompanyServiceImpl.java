package com.marketplace.service.impl;

import com.marketplace.dto.company.CompanyRequestDto;
import com.marketplace.dto.company.CompanyResponseDto;
import com.marketplace.entity.Company;
import com.marketplace.entity.Roles;
import com.marketplace.entity.User;
import com.marketplace.mapper.CompanyMapper;
import com.marketplace.repository.CompanyRepository;
import com.marketplace.repository.RolesRepository;
import com.marketplace.service.CompanyService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {
    private final RolesRepository rolesRepository;
    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;
    public CompanyServiceImpl(RolesRepository rolesRepository,
                              CompanyRepository companyRepository,
                              CompanyMapper companyMapper){
        this.rolesRepository = rolesRepository;
        this.companyRepository = companyRepository;
        this.companyMapper = companyMapper;
    }


    @Override
    public CompanyResponseDto createCompany(CompanyRequestDto dto, User currentUser) {
        Roles role = rolesRepository.findByName("ROLE_SELLER");
        boolean isSeller = false;

        for(Roles r : currentUser.getRoles()){
            if(!r.getName().equals(role.getName())){
                isSeller = true;
                break;
            }
        }

        if(!isSeller){
            throw new IllegalStateException("You are not a seller");
        }

        if(companyRepository.findByName(dto.getName()) != null){
            throw new IllegalArgumentException("A company with this name already exists");
        }

        Company company = Company
                .builder()
                .name(dto.getName())
                .owner(currentUser)
                .build();

        return companyMapper.toDto(companyRepository.save(company));

    }

    @Override
    public List<CompanyResponseDto> getMyCompanies(User currentUser) {

        return companyMapper.toDtoList(companyRepository.findAllByOwner(currentUser));


    }

    @Override
    public CompanyResponseDto updateCompany(Long companyId, CompanyRequestDto dto, User currentUser) {

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new EntityNotFoundException("Company not found by id = " + companyId));

        if (!company.getOwner().getId().equals(currentUser.getId())) {
            throw new IllegalStateException("You are not the owner of this company");
        }
        company.setName(dto.getName());
        Company updated = companyRepository.save(company);

        return companyMapper.toDto(updated);
    }

    @Override
    public void deleteCompany(Long companyId, User currentUser) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new EntityNotFoundException("Company not found by id = " + companyId));

        if (!company.getOwner().getId().equals(currentUser.getId())) {
            throw new IllegalStateException("You are not the owner of this company");
        }

        companyRepository.delete(company);
    }

    @Override
    public List<CompanyResponseDto> getAllCompanies() {
        return companyMapper.toDtoList(companyRepository.findAll());
    }

    @Override
    public CompanyResponseDto getCompanyById(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new EntityNotFoundException("Company not found"));

        return companyMapper.toDto(company);
    }
}
