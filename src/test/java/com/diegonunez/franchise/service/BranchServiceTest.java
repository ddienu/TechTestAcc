package com.diegonunez.franchise.service;

import com.diegonunez.franchise.dto.request.BranchRequest;
import com.diegonunez.franchise.dto.request.ProductRequest;
import com.diegonunez.franchise.dto.request.ProductUpdateRequest;
import com.diegonunez.franchise.dto.response.BranchDetailResponse;
import com.diegonunez.franchise.dto.response.BranchProductListResponse;
import com.diegonunez.franchise.dto.response.BranchSummaryResponse;
import com.diegonunez.franchise.dto.response.ProductDetailResponse;
import com.diegonunez.franchise.entity.Branch;
import com.diegonunez.franchise.entity.Product;
import com.diegonunez.franchise.exception.BranchNotFoundException;
import com.diegonunez.franchise.exception.ProductNotBelongsToBranchException;
import com.diegonunez.franchise.exception.ProductNotFoundException;
import com.diegonunez.franchise.mapper.IBranchMapper;
import com.diegonunez.franchise.mapper.IProductMapper;
import com.diegonunez.franchise.repository.IBranchRepository;
import com.diegonunez.franchise.repository.IProductRepository;
import com.diegonunez.franchise.service.impl.BranchService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class BranchServiceTest {

    @InjectMocks
    private BranchService branchService;

    @Mock
    private IBranchRepository branchRepository;

    @Mock
    private IProductRepository productRepository;

    @Mock
    private IProductMapper productMapper;

    @Mock
    private IBranchMapper branchMapper;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addProductToBranch_success() {
        // given
        Integer branchId = 1;
        ProductRequest productRequest = new ProductRequest();
        productRequest.setName("Producto Test");
        productRequest.setStock(10);

        Branch branch = new Branch();
        branch.setId(branchId);
        branch.setName("Sucursal Test");

        Product productSaved = new Product();
        productSaved.setName(productRequest.getName());
        productSaved.setStock(productRequest.getStock());
        productSaved.setBranch(branch);

        ProductDetailResponse response = new ProductDetailResponse();
        response.setName(productSaved.getName());
        response.setStock(productSaved.getStock());

        // when
        when(branchRepository.findById(branchId)).thenReturn(Optional.of(branch));
        when(productRepository.save(any(Product.class))).thenReturn(productSaved);
        when(productMapper.toResponse(any(Product.class))).thenReturn(response);


        ProductDetailResponse result = branchService.addProductToBranch(branchId, productRequest);

        // then
        assertNotNull(result);
        assertEquals("Producto Test", result.getName());
        assertEquals(10, result.getStock());

        verify(branchRepository, times(1)).findById(branchId);
        verify(productRepository, times(1)).save(any(Product.class));
        verify(productMapper, times(1)).toResponse(any(Product.class));
    }

    @Test
    void addProductToBranch_branchNotFound() {
        Integer branchId = 999;
        ProductRequest productRequest = new ProductRequest();
        productRequest.setName("Producto Test");
        productRequest.setStock(10);

        when(branchRepository.findById(anyInt())).thenReturn(Optional.empty());

        assertThrows(BranchNotFoundException.class, () ->
                branchService.addProductToBranch(branchId, productRequest)
        );

        verify(branchRepository, times(1)).findById(branchId);
        verifyNoInteractions(productRepository, productMapper);
    }

    @Test
    void getBranchProducts_success() {
        Integer branchId = 1;
        Branch branch = new Branch();
        branch.setId(branchId);

        Product product = new Product();
        product.setName("Prod1");

        List<Product> products = List.of(product);
        BranchProductListResponse response = new BranchProductListResponse();

        when(branchRepository.findById(branchId)).thenReturn(Optional.of(branch));
        when(productRepository.findByBranchId(branchId)).thenReturn(products);
        when(productMapper.toBranchProductListResponse(branch, products)).thenReturn(response);

        BranchProductListResponse result = branchService.getBranchProducts(branchId);

        assertNotNull(result);
        verify(branchRepository).findById(branchId);
        verify(productRepository).findByBranchId(branchId);
        verify(productMapper).toBranchProductListResponse(branch, products);
    }

    @Test
    void getBranchProducts_branchNotFound() {
        Integer branchId = 999;
        when(branchRepository.findById(branchId)).thenReturn(Optional.empty());

        assertThrows(BranchNotFoundException.class,
                () -> branchService.getBranchProducts(branchId));

        verify(branchRepository).findById(branchId);
        verifyNoInteractions(productMapper);
    }

    @Test
    void updateBranchProduct_success() {
        Integer productId = 1;
        ProductUpdateRequest updateRequest = new ProductUpdateRequest();
        updateRequest.setName("Updated");

        Product product = new Product();
        product.setProductId(productId);

        ProductDetailResponse response = new ProductDetailResponse();
        response.setName("Updated");

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        doNothing().when(productMapper).updateProductFromDto(updateRequest, product);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toResponse(product)).thenReturn(response);

        ProductDetailResponse result = branchService.updateBranchProduct(productId, updateRequest);

        assertEquals("Updated", result.getName());
        verify(productRepository).findById(productId);
        verify(productMapper).updateProductFromDto(updateRequest, product);
        verify(productRepository).save(product);
        verify(productMapper).toResponse(product);
    }

    @Test
    void updateBranchProduct_productNotFound() {
        Integer productId = 999;
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> branchService.updateBranchProduct(productId, new ProductUpdateRequest()));

        verify(productRepository).findById(productId);
        verifyNoInteractions(productMapper);
    }

    @Test
    void deleteBranchProduct_success() {
        Integer branchId = 1;
        Integer productId = 1;

        Branch branch = new Branch();
        branch.setId(branchId);

        Product product = new Product();
        product.setProductId(productId);
        product.setBranch(branch);

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        doNothing().when(productRepository).delete(product);

        Boolean result = branchService.deleteBranchProduct(productId, branchId);

        assertTrue(result);
        verify(productRepository).findById(productId);
        verify(productRepository).delete(product);
    }

    @Test
    void deleteBranchProduct_productNotFound() {
        when(productRepository.findById(999)).thenReturn(Optional.empty());
        assertThrows(ProductNotFoundException.class,
                () -> branchService.deleteBranchProduct(999, 1));
    }

    @Test
    void deleteBranchProduct_productNotBelongsToBranch() {
        Branch branch = new Branch();
        branch.setId(1);

        Branch otherBranch = new Branch();
        otherBranch.setId(2);

        Product product = new Product();
        product.setProductId(1);
        product.setBranch(otherBranch);

        when(productRepository.findById(1)).thenReturn(Optional.of(product));

        assertThrows(ProductNotBelongsToBranchException.class,
                () -> branchService.deleteBranchProduct(1, 1));
    }

    @Test
    void createBranch_success() {
        BranchRequest request = new BranchRequest();
        request.setName("Sucursal 1");

        Branch savedBranch = new Branch();
        savedBranch.setId(1);
        savedBranch.setName("Sucursal 1");

        BranchSummaryResponse response = new BranchSummaryResponse();
        response.setName("Sucursal 1");

        when(branchRepository.save(any(Branch.class))).thenReturn(savedBranch);
        when(branchMapper.toSummaryResponse(savedBranch)).thenReturn(response);

        BranchSummaryResponse result = branchService.createBranch(request);

        assertNotNull(result);
        assertEquals("Sucursal 1", result.getName());
        verify(branchRepository).save(any(Branch.class));
        verify(branchMapper).toSummaryResponse(savedBranch);
    }

    @Test
    void getBranches_success() {
        Branch b1 = new Branch();
        Branch b2 = new Branch();
        List<Branch> branches = Arrays.asList(b1, b2);

        BranchSummaryResponse r1 = new BranchSummaryResponse();
        BranchSummaryResponse r2 = new BranchSummaryResponse();

        when(branchRepository.findAll()).thenReturn(branches);
        when(branchMapper.toSummaryResponse(b1)).thenReturn(r1);
        when(branchMapper.toSummaryResponse(b2)).thenReturn(r2);

        List<BranchSummaryResponse> result = branchService.getBranches();

        assertEquals(2, result.size());
        verify(branchRepository).findAll();
        verify(branchMapper).toSummaryResponse(b1);
        verify(branchMapper).toSummaryResponse(b2);
    }

    @Test
    void getBranchById_success() {
        Branch branch = new Branch();
        branch.setId(1);

        BranchDetailResponse response = new BranchDetailResponse();

        when(branchRepository.findById(1)).thenReturn(Optional.of(branch));
        when(branchMapper.toDetailResponse(branch)).thenReturn(response);

        BranchDetailResponse result = branchService.getBranchById(1);

        assertNotNull(result);
        verify(branchRepository).findById(1);
        verify(branchMapper).toDetailResponse(branch);
    }

    @Test
    void getBranchById_branchNotFound() {
        when(branchRepository.findById(999)).thenReturn(Optional.empty());
        assertThrows(BranchNotFoundException.class, () -> branchService.getBranchById(999));
    }

    @Test
    void updateBranch_success() {
        Branch branch = new Branch();
        branch.setId(1);

        BranchRequest request = new BranchRequest();
        request.setName("Updated Branch");

        BranchSummaryResponse response = new BranchSummaryResponse();
        response.setName("Updated Branch");

        when(branchRepository.findById(1)).thenReturn(Optional.of(branch));
        when(branchRepository.save(branch)).thenReturn(branch);
        when(branchMapper.toSummaryResponse(branch)).thenReturn(response);

        BranchSummaryResponse result = branchService.updateBranch(1, request);

        assertEquals("Updated Branch", result.getName());
        verify(branchRepository).findById(1);
        verify(branchRepository).save(branch);
        verify(branchMapper).toSummaryResponse(branch);
    }

    @Test
    void updateBranch_branchNotFound() {
        when(branchRepository.findById(999)).thenReturn(Optional.empty());
        assertThrows(BranchNotFoundException.class,
                () -> branchService.updateBranch(999, new BranchRequest()));
    }

    @Test
    void deleteBranch_success() {
        Branch branch = new Branch();
        branch.setId(1);

        when(branchRepository.findById(1)).thenReturn(Optional.of(branch));
        doNothing().when(branchRepository).delete(branch);

        Boolean result = branchService.deleteBranch(1);

        assertTrue(result);
        verify(branchRepository).findById(1);
        verify(branchRepository).delete(branch);
    }

    @Test
    void deleteBranch_branchNotFound() {
        when(branchRepository.findById(999)).thenReturn(Optional.empty());
        assertThrows(BranchNotFoundException.class, () -> branchService.deleteBranch(999));
    }
}
