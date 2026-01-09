package com.diegonunez.franchise.repository;

import com.diegonunez.franchise.dto.response.MaxStockDestructResponse;
import com.diegonunez.franchise.entity.Franchise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IFranchiseRepository extends JpaRepository<Franchise, Integer> {

    @Query(value = """
            SELECT\s
                            t.franchise_id,
                            t.franchise_name,
                            t.branch_id,
                            t.branch_name,
                            t.product_id,
                            t.product_name,
                            t.stock,
                            t.rn\s
             FROM (
                 SELECT
                     f.id AS franchise_id,
                     f.name AS franchise_name,
                     b.id AS branch_id,
                     b.name AS branch_name,
                     p.product_id,
                     p.name AS product_name,
                     p.stock,
                     ROW_NUMBER() OVER (PARTITION BY b.id ORDER BY p.stock DESC) AS rn
                 FROM franchise f
                 INNER JOIN branch b ON f.id = b.franchise_id
                 INNER JOIN product p ON p.branch_id = b.id
                 WHERE f.id = :franchiseId
             ) t
             WHERE t.rn = 1;
   \s""", nativeQuery = true)
    List<MaxStockDestructResponse> findMaxStockProductsByFranchise(@Param("franchiseId") Integer franchiseId);
}
