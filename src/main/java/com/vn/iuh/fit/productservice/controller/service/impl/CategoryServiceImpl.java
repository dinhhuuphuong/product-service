package com.vn.iuh.fit.productservice.controller.service.impl;

import com.vn.iuh.fit.productservice.commonlibrary.exception.ResourceNotFoundException;
import com.vn.iuh.fit.productservice.commonlibrary.model.Category;
import com.vn.iuh.fit.productservice.commonlibrary.repository.CategoryRepository;
import com.vn.iuh.fit.productservice.controller.service.CategoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;


    @Override
    public List<Category> getAll() {
         return categoryRepository.findAll();
    }

    @Override
    public Category getById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục có ID = " + id));
    }

    @Override
    public Category create(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public Category update(Long id, Category categoryUpdate) {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy danh mục có ID = " + id));

        existing.setName(categoryUpdate.getName());
        existing.setName(categoryUpdate.getName());
        existing.setActive(categoryUpdate.isActive());
        return categoryRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy danh mục có ID = " + id);
        }
        categoryRepository.deleteById(id);
    }
}
