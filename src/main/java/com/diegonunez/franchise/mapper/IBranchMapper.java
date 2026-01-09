package com.diegonunez.franchise.mapper;

import com.diegonunez.franchise.dto.response.BranchDetailResponse;
import com.diegonunez.franchise.dto.response.BranchSummaryResponse;
import com.diegonunez.franchise.entity.Branch;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IBranchMapper {

    BranchSummaryResponse toSummaryResponse(Branch branch);
    BranchDetailResponse toDetailResponse(Branch branch);

    Branch toEntity(BranchSummaryResponse dto);
}
