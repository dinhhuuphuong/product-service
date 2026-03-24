package com.vn.iuh.fit.productservice.commonlibrary.repository;

import com.vn.iuh.fit.productservice.commonlibrary.model.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    List<ProductVariant> findByProductId(Long productId);
}
