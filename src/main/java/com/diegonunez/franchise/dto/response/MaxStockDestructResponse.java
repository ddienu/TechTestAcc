package com.diegonunez.franchise.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaxStockDestructResponse {
    private Integer franchiseId;
    private String franchiseName;
    private Integer branchId;
    private String branchName;
    private Integer productId;
    private String productName;
    private Integer stock;
    private Long rn;
}
