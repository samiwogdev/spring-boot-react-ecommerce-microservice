package com.samiwogdev.ecommerce.commondataservice.dao.sql.info;

import com.samiwogdev.ecommerce.commondataservice.entity.sql.info.OrderInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderInfoRepository extends JpaRepository<OrderInfo, Integer> {
}
