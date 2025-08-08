package com.samiwogdev.ecommerce.commondataservice.dao.sql.info;

import com.samiwogdev.ecommerce.commondataservice.entity.sql.info.BankInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankInfoRepository extends JpaRepository<BankInfo, Integer> {

}
