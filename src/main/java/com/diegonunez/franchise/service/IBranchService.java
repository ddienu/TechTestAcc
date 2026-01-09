package com.diegonunez.franchise.service;

import com.diegonunez.franchise.dto.request.BranchRequest;
import com.diegonunez.franchise.dto.request.ProductRequest;
import com.diegonunez.franchise.dto.request.ProductUpdateRequest;
import com.diegonunez.franchise.dto.response.*;

import java.util.List;

public interface IBranchService {

    ProductDetailResponse addProductToBranch(Integer branchId, ProductRequest newProduct);
    BranchProductListResponse getBranchProducts(Integer branchId);
    ProductDetailResponse updateBranchProduct(Integer productId, ProductUpdateRequest updateProduct);
    Boolean deleteBranchProduct(Integer productId, Integer branchId);
    BranchSummaryResponse createBranch(BranchRequest newBranch);
    List<BranchSummaryResponse> getBranches();
    BranchDetailResponse getBranchById(Integer branchId);
    BranchSummaryResponse updateBranch(Integer branchId, BranchRequest updatedBranch);
    Boolean deleteBranch(Integer branchId);
}
