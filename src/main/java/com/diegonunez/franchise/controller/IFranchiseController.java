package com.diegonunez.franchise.controller;

import com.diegonunez.franchise.dto.request.FranchiseRequest;
import com.diegonunez.franchise.dto.response.FranchiseDetailResponse;
import com.diegonunez.franchise.dto.response.FranchiseSummaryResponse;
import com.diegonunez.franchise.dto.response.MaxStockResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IFranchiseController {
    ResponseEntity<FranchiseSummaryResponse> createFranchise(FranchiseRequest franchiseRequest);
    ResponseEntity<List<FranchiseSummaryResponse>> getFranchises();
    ResponseEntity<FranchiseDetailResponse> getFranchiseById(Integer franchiseId);
    ResponseEntity<FranchiseSummaryResponse> updateFranchise(Integer franchiseId, FranchiseRequest franchiseRequest);
    ResponseEntity<Boolean> deleteFranchise(Integer franchiseId);
    ResponseEntity<FranchiseDetailResponse> assignBranchToFranchise(Integer franchiseId, Integer branchId);
    ResponseEntity<MaxStockResponse> maxProductsByFranchise(Integer franchiseId);
}
