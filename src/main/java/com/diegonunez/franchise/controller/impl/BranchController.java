package com.diegonunez.franchise.controller.impl;

import com.diegonunez.franchise.controller.IBranchController;
import com.diegonunez.franchise.dto.request.BranchRequest;
import com.diegonunez.franchise.dto.request.ProductRequest;
import com.diegonunez.franchise.dto.request.ProductUpdateRequest;
import com.diegonunez.franchise.dto.response.*;
import com.diegonunez.franchise.service.impl.BranchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "/api/v1/branches")
public class BranchController implements IBranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService){
        this.branchService = branchService;
    }

    @PostMapping(path = "/{branchId}/products")
    @Override
    public ResponseEntity<ProductDetailResponse> addProductToBranch(
            @PathVariable Integer branchId,
            @Valid @RequestBody ProductRequest newProduct
    ) {
        ProductDetailResponse savedProduct = branchService.addProductToBranch(branchId, newProduct);

        URI uri = URI.create("/api/v1/branches/" + branchId + "/products/" + savedProduct.getProductId());

        return ResponseEntity
                .created(uri)
                .body(
                        savedProduct
                );
    }

    @GetMapping(path = "/{branchId}")
    @Override
    public ResponseEntity<BranchProductListResponse> getBranchProducts(@PathVariable Integer branchId) {
        BranchProductListResponse productsFounded = branchService.getBranchProducts(branchId);

        return ResponseEntity.status(HttpStatus.OK).body(
                productsFounded
        );
    }

    @PutMapping(path = "/update-product/{productId}")
    @Override
    public ResponseEntity<ProductDetailResponse> updateBranchProduct(
            @PathVariable Integer productId,
            @Valid @RequestBody ProductUpdateRequest updateProduct) {
        ProductDetailResponse updatedProduct = branchService.updateBranchProduct(productId, updateProduct);

        return ResponseEntity.status(HttpStatus.OK).body(
                updatedProduct
        );
    }

    @DeleteMapping(path = "/{branchId}/products/{productId}")
    @Override
    public ResponseEntity<Boolean> deleteBranchProduct(
            @PathVariable Integer productId,
            @PathVariable Integer branchId) {

        Boolean deletedProduct = branchService.deleteBranchProduct(productId, branchId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(deletedProduct);
    }

    @PostMapping
    @Override
    public ResponseEntity<BranchSummaryResponse> createBranch(
            @Valid @RequestBody BranchRequest newBranch) {
        BranchSummaryResponse branchAdded = branchService.createBranch(newBranch);

        URI uri = URI.create("/api/v1/branches/" + branchAdded.getId());

        return ResponseEntity.created(uri).body(
                branchAdded
        );
    }

    @GetMapping
    @Override
    public ResponseEntity<List<BranchSummaryResponse>> getBranches() {

        List<BranchSummaryResponse> branchList = branchService.getBranches();

        return ResponseEntity.status(HttpStatus.OK).body(
                branchList
        );
    }

    @GetMapping(path = "/detail/{branchId}")
    @Override
    public ResponseEntity<BranchDetailResponse> getBranchById(
            @PathVariable Integer branchId) {
        BranchDetailResponse branchDetail = branchService.getBranchById(branchId);
        return ResponseEntity.status(HttpStatus.OK).body(
                branchDetail
        );
    }

    @PutMapping(path = "/{branchId}")
    @Override
    public ResponseEntity<BranchSummaryResponse> updateBranch(
            @PathVariable Integer branchId,
            @Valid @RequestBody BranchRequest updatedBranch) {
        BranchSummaryResponse branchUpdated = branchService.updateBranch(branchId, updatedBranch);

        return ResponseEntity.status(HttpStatus.OK).body(
                branchUpdated
        );
    }

    @DeleteMapping(path = "/{branchId}")
    @Override
    public ResponseEntity<Boolean> deleteBranch(
            @PathVariable Integer branchId) {
        Boolean deletedBranch = branchService.deleteBranch(branchId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                deletedBranch
        );
    }
}
