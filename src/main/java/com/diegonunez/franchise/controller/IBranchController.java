package com.diegonunez.franchise.controller;

import com.diegonunez.franchise.dto.request.BranchRequest;
import com.diegonunez.franchise.dto.request.ProductRequest;
import com.diegonunez.franchise.dto.request.ProductUpdateRequest;
import com.diegonunez.franchise.dto.response.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IBranchController {
    ResponseEntity<ProductDetailResponse> addProductToBranch(Integer branchId, ProductRequest newProduct);
    ResponseEntity<BranchProductListResponse> getBranchProducts(Integer branchId);
    ResponseEntity<ProductDetailResponse> updateBranchProduct(Integer productId, ProductUpdateRequest updateProduct);
    ResponseEntity<Boolean> deleteBranchProduct(Integer productId, Integer branchId);
    ResponseEntity<BranchSummaryResponse> createBranch(BranchRequest newBranch);
    ResponseEntity<List<BranchSummaryResponse>> getBranches();
    ResponseEntity<BranchDetailResponse> getBranchById(Integer branchId);
    ResponseEntity<BranchSummaryResponse> updateBranch(Integer branchId, BranchRequest updatedBranch);
    ResponseEntity<Boolean> deleteBranch(Integer branchId);
}
