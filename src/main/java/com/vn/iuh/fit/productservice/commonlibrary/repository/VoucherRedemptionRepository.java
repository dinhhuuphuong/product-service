package com.vn.iuh.fit.productservice.commonlibrary.repository;

import com.vn.iuh.fit.productservice.commonlibrary.model.Customer;
import com.vn.iuh.fit.productservice.commonlibrary.model.Voucher;
import com.vn.iuh.fit.productservice.commonlibrary.model.VoucherRedemption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoucherRedemptionRepository
        extends JpaRepository<VoucherRedemption, Long> {

    long countByVoucher(Voucher voucher);

    long countByVoucherAndCustomer(Voucher voucher, Customer customer);
}
