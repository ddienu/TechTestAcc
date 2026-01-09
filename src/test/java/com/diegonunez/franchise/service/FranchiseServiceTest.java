package com.diegonunez.franchise.service;

import com.diegonunez.franchise.dto.request.FranchiseRequest;
import com.diegonunez.franchise.dto.response.FranchiseDetailResponse;
import com.diegonunez.franchise.dto.response.FranchiseSummaryResponse;
import com.diegonunez.franchise.dto.response.MaxStockDestructResponse;
import com.diegonunez.franchise.dto.response.MaxStockResponse;
import com.diegonunez.franchise.entity.Branch;
import com.diegonunez.franchise.entity.Franchise;
import com.diegonunez.franchise.exception.BranchNotFoundException;
import com.diegonunez.franchise.exception.FranchiseNotFoundException;
import com.diegonunez.franchise.mapper.IFranchiseMapper;
import com.diegonunez.franchise.repository.IBranchRepository;
import com.diegonunez.franchise.repository.IFranchiseRepository;
import com.diegonunez.franchise.service.impl.FranchiseService;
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
import static org.mockito.Mockito.*;

public class FranchiseServiceTest {

    @InjectMocks
    private FranchiseService franchiseService;

    @Mock
    private IFranchiseRepository franchiseRepository;

    @Mock
    private IFranchiseMapper franchiseMapper;

    @Mock
    IBranchRepository branchRepository;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createFranchise_success() {
        FranchiseRequest request = new FranchiseRequest();
        request.setName("Franchise 1");

        Franchise savedFranchise = new Franchise();
        savedFranchise.setId(1);
        savedFranchise.setName(request.getName());

        FranchiseSummaryResponse response = new FranchiseSummaryResponse();
        response.setName(savedFranchise.getName());

        when(franchiseRepository.save(any(Franchise.class))).thenReturn(savedFranchise);
        when(franchiseMapper.toSummary(any(Franchise.class))).thenReturn(response);

        FranchiseSummaryResponse result = franchiseService.createFranchise(request);

        assertNotNull(result);
        assertEquals("Franchise 1", result.getName());
        verify(franchiseRepository).save(any(Franchise.class));
        verify(franchiseMapper).toSummary(any(Franchise.class));
    }

    // ===================== getFranchises =====================
    @Test
    void getFranchises_success() {
        Franchise f1 = new Franchise();
        Franchise f2 = new Franchise();
        List<Franchise> franchises = Arrays.asList(f1, f2);

        FranchiseSummaryResponse r1 = new FranchiseSummaryResponse();
        FranchiseSummaryResponse r2 = new FranchiseSummaryResponse();

        when(franchiseRepository.findAll()).thenReturn(franchises);
        when(franchiseMapper.toSummary(f1)).thenReturn(r1);
        when(franchiseMapper.toSummary(f2)).thenReturn(r2);

        List<FranchiseSummaryResponse> result = franchiseService.getFranchises();

        assertEquals(2, result.size());
        verify(franchiseRepository).findAll();
        verify(franchiseMapper).toSummary(f1);
        verify(franchiseMapper).toSummary(f2);
    }

    // ===================== getFranchiseById =====================
    @Test
    void getFranchiseById_success() {
        Franchise franchise = new Franchise();
        franchise.setId(1);

        FranchiseDetailResponse response = new FranchiseDetailResponse();

        when(franchiseRepository.findById(1)).thenReturn(Optional.of(franchise));
        when(franchiseMapper.toDetail(franchise)).thenReturn(response);

        FranchiseDetailResponse result = franchiseService.getFranchiseById(1);

        assertNotNull(result);
        verify(franchiseRepository).findById(1);
        verify(franchiseMapper).toDetail(franchise);
    }

    @Test
    void getFranchiseById_notFound() {
        when(franchiseRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(FranchiseNotFoundException.class,
                () -> franchiseService.getFranchiseById(999));
    }

    @Test
    void updateFranchise_success() {
        Franchise franchise = new Franchise();
        franchise.setId(1);

        FranchiseRequest request = new FranchiseRequest();
        request.setName("Updated Franchise");

        FranchiseSummaryResponse response = new FranchiseSummaryResponse();
        response.setName("Updated Franchise");

        when(franchiseRepository.findById(1)).thenReturn(Optional.of(franchise));
        doNothing().when(franchiseMapper).updateFranchiseFromDto(request, franchise);
        when(franchiseRepository.save(franchise)).thenReturn(franchise);
        when(franchiseMapper.toSummary(franchise)).thenReturn(response);

        FranchiseSummaryResponse result = franchiseService.updateFranchise(1, request);

        assertEquals("Updated Franchise", result.getName());
        verify(franchiseRepository).findById(1);
        verify(franchiseMapper).updateFranchiseFromDto(request, franchise);
        verify(franchiseRepository).save(franchise);
        verify(franchiseMapper).toSummary(franchise);
    }

    @Test
    void updateFranchise_notFound() {
        when(franchiseRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(FranchiseNotFoundException.class,
                () -> franchiseService.updateFranchise(999, new FranchiseRequest()));
    }


    @Test
    void deleteFranchise_success() {
        Franchise franchise = new Franchise();
        franchise.setId(1);

        when(franchiseRepository.findById(1)).thenReturn(Optional.of(franchise));
        doNothing().when(franchiseRepository).delete(franchise);

        Boolean result = franchiseService.deleteFranchise(1);

        assertTrue(result);
        verify(franchiseRepository).findById(1);
        verify(franchiseRepository).delete(franchise);
    }

    @Test
    void deleteFranchise_notFound() {
        when(franchiseRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(FranchiseNotFoundException.class,
                () -> franchiseService.deleteFranchise(999));
    }

    @Test
    void assignBranchToFranchise_success() {
        Franchise franchise = new Franchise();
        franchise.setId(1);
        franchise.setBranches(new java.util.ArrayList<>());

        Branch branch = new Branch();
        branch.setId(2);

        FranchiseDetailResponse response = new FranchiseDetailResponse();

        when(franchiseRepository.findById(1)).thenReturn(Optional.of(franchise));
        when(branchRepository.findById(2)).thenReturn(Optional.of(branch));
        when(franchiseMapper.toDetail(franchise)).thenReturn(response);

        FranchiseDetailResponse result = franchiseService.assignBranchToFranchise(1, 2);

        assertNotNull(result);
        assertTrue(franchise.getBranches().contains(branch));
        assertEquals(franchise, branch.getFranchise());
        verify(franchiseRepository).findById(1);
        verify(branchRepository).findById(2);
        verify(franchiseMapper).toDetail(franchise);
    }

    @Test
    void assignBranchToFranchise_franchiseNotFound() {
        when(franchiseRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(FranchiseNotFoundException.class,
                () -> franchiseService.assignBranchToFranchise(999, 1));
    }

    @Test
    void assignBranchToFranchise_branchNotFound() {
        Franchise franchise = new Franchise();
        franchise.setId(1);
        when(franchiseRepository.findById(1)).thenReturn(Optional.of(franchise));
        when(branchRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(BranchNotFoundException.class,
                () -> franchiseService.assignBranchToFranchise(1, 999));
    }

    @Test
    void getMaxProductsByFranchise_success() {
        Franchise franchise = new Franchise();
        franchise.setId(1);
        franchise.setName("Franchise 1");

        MaxStockDestructResponse p1 = new MaxStockDestructResponse();

        p1.setFranchiseId(1);
        p1.setFranchiseName("Franchise 1");
        p1.setBranchId(franchise.getId());
        p1.setBranchName(franchise.getName());
        p1.setProductId(1);
        p1.setProductName("Product 1");
        p1.setStock(100);
        p1.setRn(1L);

        when(franchiseRepository.findById(1)).thenReturn(Optional.of(franchise));
        when(franchiseRepository.findMaxStockProductsByFranchise(1)).thenReturn(List.of(p1));

        MaxStockResponse result = franchiseService.getMaxProductsByFranchise(1);

        assertNotNull(result);
        assertEquals("Franchise 1", result.getFranchiseName());
        assertEquals(1, result.getProductsWithMaxStock().size());
        assertEquals("Product 1", result.getProductsWithMaxStock().get(0).getName());
        verify(franchiseRepository).findById(1);
        verify(franchiseRepository).findMaxStockProductsByFranchise(1);
    }

    @Test
    void getMaxProductsByFranchise_franchiseNotFound() {
        when(franchiseRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(FranchiseNotFoundException.class,
                () -> franchiseService.getMaxProductsByFranchise(999));
    }
}

