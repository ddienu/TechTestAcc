package com.diegonunez.franchise.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProductSummaryResponse {
    private Integer productId;
    private String name;
    private Integer stock;
}
