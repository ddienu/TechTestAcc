package com.diegonunez.franchise.service.impl;

import com.diegonunez.franchise.dto.request.FranchiseRequest;
import com.diegonunez.franchise.dto.response.*;
import com.diegonunez.franchise.entity.Branch;
import com.diegonunez.franchise.entity.Franchise;
import com.diegonunez.franchise.exception.BranchNotFoundException;
import com.diegonunez.franchise.exception.FranchiseNotFoundException;
import com.diegonunez.franchise.mapper.IFranchiseMapper;
import com.diegonunez.franchise.repository.IBranchRepository;
import com.diegonunez.franchise.repository.IFranchiseRepository;
import com.diegonunez.franchise.service.IFranchiseService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FranchiseService implements IFranchiseService {

    private final IFranchiseRepository franchiseRepository;
    private final IFranchiseMapper franchiseMapper;
    private final IBranchRepository branchRepository;

    public FranchiseService(
            IFranchiseRepository franchiseRepository,
            IFranchiseMapper franchiseMapper,
            IBranchRepository branchRepository
    ){
        this.franchiseRepository = franchiseRepository;
        this.franchiseMapper = franchiseMapper;
        this.branchRepository = branchRepository;
    }

    @Override
    @Transactional
    public FranchiseSummaryResponse createFranchise(FranchiseRequest franchiseRequest) {
        Franchise newFranchise = new Franchise();
        newFranchise.setName(franchiseRequest.getName());

        franchiseRepository.save(newFranchise);

        return franchiseMapper.toSummary(newFranchise);
    }

    @Override
    public List<FranchiseSummaryResponse> getFranchises() {
        List<Franchise> franchises = franchiseRepository.findAll();
        return franchises.stream().map(
                franchiseMapper::toSummary
        ).toList();
    }

    @Override
    public FranchiseDetailResponse getFranchiseById(Integer franchiseId) {
        Franchise franchiseFounded = franchiseRepository.findById(franchiseId).orElseThrow(
                () -> new FranchiseNotFoundException("Franchise not found")
        );

        return franchiseMapper.toDetail(franchiseFounded);
    }

    @Override
    @Transactional
    public FranchiseSummaryResponse updateFranchise(Integer franchiseId, FranchiseRequest franchiseRequest) {
        Franchise franchiseFounded = franchiseRepository.findById(franchiseId).orElseThrow(
                () -> new FranchiseNotFoundException("Franchise not found")
        );

        franchiseMapper.updateFranchiseFromDto(franchiseRequest, franchiseFounded);
        franchiseRepository.save(franchiseFounded);

        return franchiseMapper.toSummary(franchiseFounded);
    }

    @Override
    @Transactional
    public Boolean deleteFranchise(Integer franchiseId) {
        Franchise franchiseFounded = franchiseRepository.findById(franchiseId).orElseThrow(
                () -> new FranchiseNotFoundException("Franchise not found")
        );

        franchiseRepository.delete(franchiseFounded);

        return true;
    }

    @Transactional
    @Override
    public FranchiseDetailResponse assignBranchToFranchise(Integer franchiseId, Integer branchId) {
        Franchise franchiseFounded = franchiseRepository.findById(franchiseId).orElseThrow(
                () -> new FranchiseNotFoundException("Franchise not found")
        );

        Branch branchFounded = branchRepository.findById(branchId).orElseThrow(
                () -> new BranchNotFoundException("Branch not found")
        );

        branchFounded.setFranchise(franchiseFounded);
        franchiseFounded.getBranches().add(branchFounded);

        return franchiseMapper.toDetail(franchiseFounded);
    }

    @Override
    public MaxStockResponse getMaxProductsByFranchise(Integer franchiseId) {
        Franchise franchiseFounded = franchiseRepository.findById(franchiseId).orElseThrow(
                () -> new FranchiseNotFoundException("Franchise not found")
        );

        List<MaxStockDestructResponse> products = franchiseRepository.findMaxStockProductsByFranchise(franchiseId);

        List<ProductDetailResponse> productDetails = products.stream()
                .map(p -> new ProductDetailResponse(
                        p.getProductId(),
                        p.getProductName(),
                        p.getStock(),
                        new BranchSummaryResponse(
                                p.getBranchId(),
                                p.getBranchName()
                        )
                ))
                .toList();

        return new MaxStockResponse(
                franchiseFounded.getId(),
                franchiseFounded.getName(),
                productDetails
        );
    }
}