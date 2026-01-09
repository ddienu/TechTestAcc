package com.diegonunez.franchise.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BranchRequest {
    @NotNull(message = "Branch name cannot be null")
    @NotEmpty(message = "Branch name cannot be empty")
    private String name;

}
