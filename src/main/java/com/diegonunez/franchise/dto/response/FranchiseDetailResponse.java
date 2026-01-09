package com.diegonunez.franchise.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@JsonPropertyOrder({ "id", "name", "branches" })
public class FranchiseDetailResponse {
    private Integer id;
    private String name;
    private List<BranchSummaryResponse> branches = new ArrayList<>();
}
