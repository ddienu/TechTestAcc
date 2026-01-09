package com.diegonunez.franchise.config;

import com.diegonunez.franchise.entity.Branch;
import com.diegonunez.franchise.entity.Franchise;
import com.diegonunez.franchise.entity.Product;
import com.diegonunez.franchise.repository.IBranchRepository;
import com.diegonunez.franchise.repository.IFranchiseRepository;
import com.diegonunez.franchise.repository.IProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Configuration
@Profile("dev")
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(
            IFranchiseRepository franchiseRepository,
            IBranchRepository branchRepository,
            IProductRepository productRepository
    ) {
        return args -> {

            if (franchiseRepository.count() > 0) {
                return;
            }

            /* =========================
               FRANCHISES
            ========================== */
            Franchise subway = new Franchise();
            subway.setName("Subway");

            Franchise mcdonalds = new Franchise();
            mcdonalds.setName("McDonald's");

            Franchise kfc = new Franchise();
            kfc.setName("KFC");

            franchiseRepository.saveAll(List.of(subway, mcdonalds, kfc));

            /* =========================
               BRANCHES
            ========================== */

            if (branchRepository.count() > 0) {
                return;
            }

            Branch subway1 = new Branch();
            subway1.setFranchise(subway);
            subway1.setName("20 de Julio");

            Branch subway2 = new Branch();
            subway2.setFranchise(subway);
            subway2.setName("7 de Agosto");

            Branch subway3 = new Branch();
            subway3.setFranchise(subway);
            subway3.setName("Chapinero");

            Branch mc1 = new Branch();
            mc1.setFranchise(mcdonalds);
            mc1.setName("Centro");

            Branch mc2 = new Branch();
            mc2.setFranchise(mcdonalds);
            mc2.setName("Norte");

            Branch mc3 = new Branch();
            mc3.setFranchise(mcdonalds);
            mc3.setName("Sur");

            Branch kfc1 = new Branch();
            kfc1.setFranchise(kfc);
            kfc1.setName("Portal 80");

            Branch kfc2 = new Branch();
            kfc2.setFranchise(kfc);
            kfc2.setName("Unicentro");

            Branch kfc3 = new Branch();
            kfc3.setFranchise(kfc);
            kfc3.setName("Gran Estación");

            branchRepository.saveAll(
                    List.of(
                            subway1, subway2, subway3,
                            mc1, mc2, mc3,
                            kfc1, kfc2, kfc3
                    )
            );

            /* =========================
               PRODUCTS
            ========================== */

            if (productRepository.count() > 0) {
                return;
            }

            Product p1 = new Product();
            p1.setName("Italian BMT");
            p1.setStock(10);
            p1.setBranch(subway1);

            Product p2 = new Product();
            p2.setName("Chicken Teriyaki");
            p2.setStock(20);
            p2.setBranch(subway1);

            Product p3 = new Product();
            p3.setName("Veggie Delight");
            p3.setStock(5);
            p3.setBranch(subway2);

            Product p4 = new Product();
            p4.setName("Big Mac");
            p4.setStock(30);
            p4.setBranch(mc1);

            Product p5 = new Product();
            p5.setName("McChicken");
            p5.setStock(18);
            p5.setBranch(mc1);

            Product p6 = new Product();
            p6.setName("Papas Grandes");
            p6.setStock(40);
            p6.setBranch(mc2);

            productRepository.saveAll(List.of(p1, p2, p3, p4, p5, p6));
        };
    }
}

