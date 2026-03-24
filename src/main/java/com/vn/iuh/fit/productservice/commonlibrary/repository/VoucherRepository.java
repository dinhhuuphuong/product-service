package com.vn.iuh.fit.productservice.commonlibrary.repository;

import com.vn.iuh.fit.productservice.commonlibrary.model.Voucher;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VoucherRepository extends JpaRepository<Voucher, Long> {

    boolean existsByCode(String code);

    @EntityGraph(attributePaths = {"categories", "brands", "products"})
    Optional<Voucher> findById(Long id);

    Optional<Voucher> findByCode(String code);

    //thêm cho apply voucher - test
    Optional<Voucher> findByCodeIgnoreCase(String code);

}
