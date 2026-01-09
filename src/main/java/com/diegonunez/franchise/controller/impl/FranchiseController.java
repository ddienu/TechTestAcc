package com.diegonunez.franchise.controller.impl;

import com.diegonunez.franchise.controller.IFranchiseController;
import com.diegonunez.franchise.dto.request.FranchiseRequest;
import com.diegonunez.franchise.dto.response.FranchiseDetailResponse;
import com.diegonunez.franchise.dto.response.FranchiseSummaryResponse;
import com.diegonunez.franchise.dto.response.MaxStockResponse;
import com.diegonunez.franchise.service.impl.FranchiseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "/api/v1/franchises")
public class FranchiseController implements IFranchiseController {

    private final FranchiseService franchiseService;

    public FranchiseController(FranchiseService franchiseService){
        this.franchiseService = franchiseService;
    }

    @PostMapping
    @Override
    public ResponseEntity<FranchiseSummaryResponse> createFranchise(
            @Valid @RequestBody FranchiseRequest franchiseRequest) {

        FranchiseSummaryResponse newFranchise = franchiseService.createFranchise(franchiseRequest);

        URI uri = URI.create("/api/v1/franchises/"+newFranchise.getId());

        return ResponseEntity.created(uri).body(
                newFranchise
        );
    }

    @GetMapping
    @Override
    public ResponseEntity<List<FranchiseSummaryResponse>> getFranchises() {
        List<FranchiseSummaryResponse> franchises = franchiseService.getFranchises();

        return ResponseEntity.status(HttpStatus.OK).body(
                franchises
        );
    }

    @GetMapping(path = "/{franchiseId}")
    @Override
    public ResponseEntity<FranchiseDetailResponse> getFranchiseById(
            @PathVariable Integer franchiseId
    ) {
        FranchiseDetailResponse franchiseFounded = franchiseService.getFranchiseById(franchiseId);

        return ResponseEntity.status(HttpStatus.OK).body(
                franchiseFounded
        );
    }

    @PutMapping(path = "/{franchiseId}")
    @Override
    public ResponseEntity<FranchiseSummaryResponse> updateFranchise(
            @PathVariable Integer franchiseId,
            @Valid @RequestBody FranchiseRequest franchiseRequest
    ) {
        FranchiseSummaryResponse franchiseUpdated = franchiseService.updateFranchise(franchiseId, franchiseRequest);

        return ResponseEntity.status(HttpStatus.OK).body(
                franchiseUpdated
        );
    }

    @DeleteMapping(path = "/{franchiseId}")
    @Override
    public ResponseEntity<Boolean> deleteFranchise(
            @PathVariable Integer franchiseId
    ) {
        Boolean deletedFranchise = franchiseService.deleteFranchise(franchiseId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                deletedFranchise
        );
    }

    @PostMapping(path = "/{franchiseId}/branches/{branchId}")
    @Override
    public ResponseEntity<FranchiseDetailResponse> assignBranchToFranchise(
            @PathVariable Integer franchiseId,
            @PathVariable Integer branchId
    ) {
        FranchiseDetailResponse assignedBranch = franchiseService.assignBranchToFranchise(franchiseId, branchId);

        return ResponseEntity.status(HttpStatus.OK).body(
                assignedBranch
        );
    }

    @GetMapping(path = "/{franchiseId}/branches/max-stock")
    @Override
    public ResponseEntity<MaxStockResponse> maxProductsByFranchise(
            @PathVariable Integer franchiseId
    ) {
        MaxStockResponse result = franchiseService.getMaxProductsByFranchise(franchiseId);
        return ResponseEntity.status(HttpStatus.OK).body(
                result
        );
    }
}
