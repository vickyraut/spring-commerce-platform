package com.codemonk.ecom_application.service;

import com.codemonk.ecom_application.dto.ProductRequest;
import com.codemonk.ecom_application.dto.ProductResponse;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    public ProductResponse createProduct(ProductRequest productRequest);

    public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest);

    public List<ProductResponse> getProducts();

    public List<ProductResponse> searchProducts(String keyword);

    public boolean deleteProduct(Long id);
}
