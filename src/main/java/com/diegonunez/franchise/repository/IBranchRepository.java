package com.diegonunez.franchise.repository;

import com.diegonunez.franchise.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBranchRepository extends JpaRepository<Branch, Integer> {
}
