package com.diegonunez.franchise.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaxStockResponse {
    private Integer franchiseId;
    private String franchiseName;
    private List<ProductDetailResponse> productsWithMaxStock;
}
