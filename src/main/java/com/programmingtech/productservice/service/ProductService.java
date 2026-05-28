package com.programmingtech.productservice.service;

import com.programmingtech.productservice.dto.request.ProductRequest;
import com.programmingtech.productservice.dto.response.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    void createProduct(ProductRequest product);

    // Improve this by using pagination later
    List<ProductResponse> getAllProduct();
}
