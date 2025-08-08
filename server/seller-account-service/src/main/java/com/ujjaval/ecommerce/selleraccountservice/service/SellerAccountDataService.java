package com.samiwogdev.ecommerce.selleraccountservice.service;


import com.samiwogdev.ecommerce.selleraccountservice.entity.nosql.SellerBulkInfo;
import com.samiwogdev.ecommerce.selleraccountservice.entity.sql.SellerInfo;

public interface SellerAccountDataService {

    public SellerInfo findSellerById(Integer sellerId);

    public void save();

    public void saveInMongo();

    public SellerBulkInfo findMongoAddressById();
}

