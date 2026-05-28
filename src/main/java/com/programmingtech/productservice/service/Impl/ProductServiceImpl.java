package com.programmingtech.productservice.service.Impl;

import com.programmingtech.productservice.dto.request.ProductRequest;
import com.programmingtech.productservice.dto.response.ProductResponse;
import com.programmingtech.productservice.entity.Product;
import com.programmingtech.productservice.repository.ProductRepository;
import com.programmingtech.productservice.service.ProductService;
import com.programmingtech.productservice.utils.ProductUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public void createProduct(ProductRequest product) {
        Product newProduct = ProductUtils.productRequestToProduct(product);
        productRepository.save(newProduct);
        log.info("Product {} created successfully", newProduct.getId());
    }

    public List<ProductResponse> getAllProduct() {
        List<Product> products = productRepository.findAll();
        log.info("All products fetched successfully");
        return ProductUtils.productToProductResponse(products);
    }


}
