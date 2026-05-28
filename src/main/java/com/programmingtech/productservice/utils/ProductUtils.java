package com.programmingtech.productservice.utils;

import com.programmingtech.productservice.dto.request.ProductRequest;
import com.programmingtech.productservice.dto.response.ProductResponse;
import com.programmingtech.productservice.entity.Product;

import java.util.List;

public class ProductUtils {

    public static Product productRequestToProduct(ProductRequest productRequest) {
        return Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build();
    }

    public static List<ProductResponse> productToProductResponse(List<Product> products) {
        return products.stream().map(p-> ProductResponse.builder().id(p.getId()).name(p.getName()).description(p.getDescription()).price(p.getPrice()).build()).toList();
    }

}
