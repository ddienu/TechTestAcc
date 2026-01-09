package com.diegonunez.franchise.mapper;

import com.diegonunez.franchise.dto.request.ProductRequest;
import com.diegonunez.franchise.dto.request.ProductUpdateRequest;
import com.diegonunez.franchise.dto.response.BranchProductListResponse;
import com.diegonunez.franchise.dto.response.ProductDetailResponse;
import com.diegonunez.franchise.dto.response.ProductSummaryResponse;
import com.diegonunez.franchise.entity.Branch;
import com.diegonunez.franchise.entity.Product;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = IBranchMapper.class)
public interface IProductMapper {

    ProductDetailResponse toResponse(Product product);

    ProductSummaryResponse toSummaryResponse(Product product);

    List<ProductSummaryResponse> toProductSummaryResponseList(List<Product> products);

    @Mapping(source = "branch", target = "branch")
    BranchProductListResponse toBranchProductListResponse(Branch branch, List<Product> products);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProductFromDto(ProductUpdateRequest dto, @MappingTarget Product entity);

    Product toEntity(ProductDetailResponse dto);
}
