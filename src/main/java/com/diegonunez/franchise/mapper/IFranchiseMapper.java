package com.diegonunez.franchise.mapper;

import com.diegonunez.franchise.dto.request.FranchiseRequest;
import com.diegonunez.franchise.dto.request.ProductUpdateRequest;
import com.diegonunez.franchise.dto.response.FranchiseDetailResponse;
import com.diegonunez.franchise.dto.response.FranchiseSummaryResponse;
import com.diegonunez.franchise.entity.Franchise;
import com.diegonunez.franchise.entity.Product;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface IFranchiseMapper {

    FranchiseDetailResponse toDetail(Franchise franchise);
    FranchiseSummaryResponse toSummary(Franchise franchise);
    Franchise toEntityDetail(FranchiseDetailResponse franchiseDetailResponse);
    Franchise toEntitySummary(FranchiseSummaryResponse franchiseSummaryResponse);
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFranchiseFromDto(FranchiseRequest dto, @MappingTarget Franchise entity);
}
