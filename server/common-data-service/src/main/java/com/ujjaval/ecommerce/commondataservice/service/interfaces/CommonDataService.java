package com.samiwogdev.ecommerce.commondataservice.service.interfaces;

import com.samiwogdev.ecommerce.commondataservice.dto.ProductInfoDTO;
import com.samiwogdev.ecommerce.commondataservice.entity.sql.info.ProductInfo;
import com.samiwogdev.ecommerce.commondataservice.model.FilterAttributesResponse;
import com.samiwogdev.ecommerce.commondataservice.model.HomeTabsDataResponse;
import com.samiwogdev.ecommerce.commondataservice.model.MainScreenResponse;
import com.samiwogdev.ecommerce.commondataservice.model.SearchSuggestionResponse;

import java.util.HashMap;
import java.util.List;

public interface CommonDataService {

    MainScreenResponse getHomeScreenData(String apiName);

    FilterAttributesResponse getFilterAttributesByProducts(String queryParams);

    ProductInfoDTO getProductsByCategories(String queryParams);

    HashMap<Integer, ProductInfo> getProductsById(String queryParams);

    HomeTabsDataResponse getBrandsAndApparelsByGender(String apiName);

    SearchSuggestionResponse getSearchSuggestionList();
}

