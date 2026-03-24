package com.vn.iuh.fit.productservice.commonlibrary.repository;

import com.vn.iuh.fit.productservice.commonlibrary.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
