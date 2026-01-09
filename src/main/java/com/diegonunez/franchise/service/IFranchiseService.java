package com.diegonunez.franchise.service;

import com.diegonunez.franchise.dto.request.FranchiseRequest;
import com.diegonunez.franchise.dto.response.FranchiseDetailResponse;
import com.diegonunez.franchise.dto.response.FranchiseSummaryResponse;
import com.diegonunez.franchise.dto.response.MaxStockResponse;

import java.util.List;

public interface IFranchiseService {

    FranchiseSummaryResponse createFranchise(FranchiseRequest franchiseRequest);
    List<FranchiseSummaryResponse> getFranchises();
    FranchiseDetailResponse getFranchiseById(Integer franchiseId);
    FranchiseSummaryResponse updateFranchise(Integer franchiseId, FranchiseRequest franchiseRequest);
    Boolean deleteFranchise(Integer franchiseId);
    FranchiseDetailResponse assignBranchToFranchise(Integer franchiseId, Integer branchId);
    MaxStockResponse getMaxProductsByFranchise(Integer franchiseId);
}
