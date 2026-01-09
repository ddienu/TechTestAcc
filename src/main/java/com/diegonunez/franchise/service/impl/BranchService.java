package com.diegonunez.franchise.service.impl;

import com.diegonunez.franchise.dto.request.BranchRequest;
import com.diegonunez.franchise.dto.request.ProductRequest;
import com.diegonunez.franchise.dto.request.ProductUpdateRequest;
import com.diegonunez.franchise.dto.response.*;
import com.diegonunez.franchise.entity.Branch;
import com.diegonunez.franchise.entity.Product;
import com.diegonunez.franchise.exception.BranchNotFoundException;
import com.diegonunez.franchise.exception.ProductNotBelongsToBranchException;
import com.diegonunez.franchise.exception.ProductNotFoundException;
import com.diegonunez.franchise.mapper.IBranchMapper;
import com.diegonunez.franchise.mapper.IProductMapper;
import com.diegonunez.franchise.repository.IBranchRepository;
import com.diegonunez.franchise.repository.IProductRepository;
import com.diegonunez.franchise.service.IBranchService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService implements IBranchService {

    private final IBranchRepository branchRepository;
    private final IProductRepository productRepository;
    private final IProductMapper productMapper;
    private final IBranchMapper branchMapper;

    public BranchService(
            IBranchRepository branchRepository,
            IProductRepository productRepository,
            IProductMapper productMapper,
            IBranchMapper branchMapper
    ){
        this.branchRepository = branchRepository;
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.branchMapper = branchMapper;
    }

    @Override
    @Transactional
    public ProductDetailResponse addProductToBranch(Integer branchId, ProductRequest newProduct) {
        Branch branchFounded = branchRepository.findById(branchId).orElseThrow(
                () -> new BranchNotFoundException("Branch not founded")
        );

        Product assignedProductToBranch = new Product();
        assignedProductToBranch.setName(newProduct.getName());
        assignedProductToBranch.setStock(newProduct.getStock());
        assignedProductToBranch.setBranch(branchFounded);

        //Save the product
        productRepository.save(assignedProductToBranch);

        return productMapper.toResponse(assignedProductToBranch);
    }

    @Override
    public BranchProductListResponse getBranchProducts(Integer branchId) {
        List<Product> productsFounded = productRepository.findByBranchId(branchId);
        Branch branchFounded = branchRepository.findById(branchId).orElseThrow(
                () -> new BranchNotFoundException("Branch not found")
        );

        return productMapper.toBranchProductListResponse(branchFounded, productsFounded);
    }

    @Override
    @Transactional
    public ProductDetailResponse updateBranchProduct(Integer productId, ProductUpdateRequest updateProduct) {
        Product productFounded = productRepository.findById(productId).orElseThrow(
                () -> new ProductNotFoundException("Product not found")
        );

        productMapper.updateProductFromDto(updateProduct, productFounded);

        productRepository.save(productFounded);

        return productMapper.toResponse(productFounded);
    }

    @Override
    @Transactional
    public Boolean deleteBranchProduct(Integer productId, Integer branchId) {
        Product productFounded = productRepository.findById(productId).orElseThrow(
                () -> new ProductNotFoundException("Product not found")
        );

        if(!productFounded.getBranch().getId().equals(branchId)){
            throw new ProductNotBelongsToBranchException("The product doesn't belongs to the request branch");
        }

        productRepository.delete(productFounded);

        return true;
    }

    @Override
    @Transactional
    public BranchSummaryResponse createBranch(BranchRequest newBranch) {

        Branch addedBranch = new Branch();
        addedBranch.setName(newBranch.getName());

        Branch branchSaved = branchRepository.save(addedBranch);
        return branchMapper.toSummaryResponse(branchSaved);
    }

    @Override
    public List<BranchSummaryResponse> getBranches() {
        List<Branch> branchList = branchRepository.findAll();
        return  branchList.stream().map(
                branchMapper::toSummaryResponse
        ).toList();
    }

    @Override
    public BranchDetailResponse getBranchById(Integer branchId) {

        Branch branchFounded = branchRepository.findById(branchId).orElseThrow(
                () -> new BranchNotFoundException("Branch not founded")
        );

        return branchMapper.toDetailResponse(branchFounded);
    }

    @Override
    @Transactional
    public BranchSummaryResponse updateBranch(Integer branchId, BranchRequest updatedBranch) {
        Branch branchFounded = branchRepository.findById(branchId).orElseThrow(
                () -> new BranchNotFoundException("Branch not found")
        );

        branchFounded.setName(updatedBranch.getName());
        branchRepository.save(branchFounded);
        return branchMapper.toSummaryResponse(branchFounded);
    }

    @Override
    @Transactional
    public Boolean deleteBranch(Integer branchId) {
        Branch branchFounded = branchRepository.findById(branchId).orElseThrow(
                () -> new BranchNotFoundException("Branch not found")
        );

        branchRepository.delete(branchFounded);
        return true;
    }
}
