package com.marketplace.controller;

import com.marketplace.dto.company.CompanyRequestDto;
import com.marketplace.dto.company.CompanyResponseDto;
import com.marketplace.entity.User;
import com.marketplace.service.CompanyService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/company")
public class CompanyRestController {
    private final CompanyService companyService;

    public CompanyRestController(CompanyService companyService){
        this.companyService = companyService;
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('SELLER')")
    public CompanyResponseDto createCompany(@RequestBody CompanyRequestDto dto,
                                            @AuthenticationPrincipal User currentUser){
        return companyService.createCompany(dto, currentUser);
    }

    @GetMapping("my")
    @PreAuthorize("hasRole('SELLER')")
    public List<CompanyResponseDto> getMyCompanies(
            @AuthenticationPrincipal User currentUser){
        return companyService.getMyCompanies(currentUser);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER')")
    public CompanyResponseDto updateCompany(
            @PathVariable Long id,
            @RequestBody CompanyRequestDto dto,
            @AuthenticationPrincipal User currentUser
    ) {
        return companyService.updateCompany(id, dto, currentUser);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SELLER')")
    public void deleteCompany(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser
    ) {
        companyService.deleteCompany(id, currentUser);
    }

    @GetMapping
    public List<CompanyResponseDto> getAllCompanies() {
        return companyService.getAllCompanies();
    }

    @GetMapping("/{id}")
    public CompanyResponseDto getCompany(@PathVariable Long id) {
        return companyService.getCompanyById(id);
    }

}
