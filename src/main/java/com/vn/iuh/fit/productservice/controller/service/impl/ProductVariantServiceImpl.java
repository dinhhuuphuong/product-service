package com.vn.iuh.fit.productservice.controller.service.impl;

import com.vn.iuh.fit.productservice.commonlibrary.exception.ResourceNotFoundException;
import com.vn.iuh.fit.productservice.commonlibrary.model.Product;
import com.vn.iuh.fit.productservice.commonlibrary.model.ProductVariant;
import com.vn.iuh.fit.productservice.commonlibrary.repository.ProductRepository;
import com.vn.iuh.fit.productservice.commonlibrary.repository.ProductVariantRepository;
import com.vn.iuh.fit.productservice.controller.service.ProductVariantService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductVariantServiceImpl implements ProductVariantService {

    private final ProductVariantRepository variantRepository;
    private final ProductRepository productRepository;

    @Override
    public List<ProductVariant> getAll() {
        return variantRepository.findAll();
    }

    @Override
    public ProductVariant getById(Long id) {
        return variantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy biến thể có ID = " + id));
    }

    @Override
    public List<ProductVariant> getByProductId(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Không tìm thấy sản phẩm có ID = " + productId);
        }
        return variantRepository.findByProductId(productId);
    }

    @Override
    public ProductVariant create(ProductVariant variant) {
        // Kiểm tra product tồn tại
        if (variant.getProduct() == null || variant.getProduct().getId() == null) {
            throw new IllegalArgumentException("Product của variant không được null.");
        }

        Product product = productRepository.findById(variant.getProduct().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm có ID = " + variant.getProduct().getId()));

        variant.setProduct(product);
        return variantRepository.save(variant);
    }

    @Override
    public ProductVariant update(Long id, ProductVariant variantUpdate) {
        ProductVariant existing = variantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy biến thể có ID = " + id));

        existing.setVariantName(variantUpdate.getVariantName());
        existing.setPrice(variantUpdate.getPrice());
        existing.setQuantity(variantUpdate.getQuantity());
        existing.setImageUrls(variantUpdate.getImageUrls());

        // Nếu có thay đổi product
        if (variantUpdate.getProduct() != null && variantUpdate.getProduct().getId() != null) {
            Product newProduct = productRepository.findById(variantUpdate.getProduct().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm có ID = " + variantUpdate.getProduct().getId()));
            existing.setProduct(newProduct);
        }

        return variantRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!variantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không tìm thấy biến thể có ID = " + id);
        }
        variantRepository.deleteById(id);
    }
    @Override
    public void increaseStock(Long variantId, int quantity) {
        //  Kiểm tra tham số đầu vào
        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng hoàn kho phải là số dương.");
        }

        // Tìm ProductVariant theo ID
        ProductVariant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy biến thể sản phẩm ID: " + variantId));
        // Lấy tồn kho hiện tại và cộng thêm số lượng hoàn trả
        variant.setQuantity(variant.getQuantity() + quantity);

        // Lưu thay đổi vào cơ sở dữ liệu
        variantRepository.save(variant);
    }
}
