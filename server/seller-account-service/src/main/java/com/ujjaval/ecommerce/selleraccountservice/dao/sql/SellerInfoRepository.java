package com.samiwogdev.ecommerce.selleraccountservice.dao.sql;

import com.samiwogdev.ecommerce.selleraccountservice.entity.sql.SellerInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerInfoRepository extends JpaRepository<SellerInfo, Integer> {
}
