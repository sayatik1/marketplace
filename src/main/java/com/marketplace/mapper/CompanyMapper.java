package com.marketplace.mapper;

import com.marketplace.dto.company.CompanyRequestDto;
import com.marketplace.dto.company.CompanyResponseDto;
import com.marketplace.entity.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    @Mapping(source = "owner.id", target = "ownerId")
    CompanyResponseDto toDto(Company company);

    @Mapping(target = "owner", ignore = true)
    Company toEntity(CompanyRequestDto dto);

    List<CompanyResponseDto> toDtoList(List<Company> companies);
}
