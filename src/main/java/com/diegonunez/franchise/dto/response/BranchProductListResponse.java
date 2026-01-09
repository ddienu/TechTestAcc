package com.diegonunez.franchise.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class BranchProductListResponse {
    private BranchSummaryResponse branch;
    private List<ProductSummaryResponse> products;
}
