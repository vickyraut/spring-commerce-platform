package com.codemonk.ecom_application;

import com.codemonk.ecom_application.dto.ProductRequest;
import com.codemonk.ecom_application.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ProductServiceTests {
    @Autowired ProductService service;

    @Test
    void creationMapsRequestAndGeneratedFields() {
        ProductRequest request = new ProductRequest();
        request.setName("Notebook");
        request.setDescription("Lined paper");
        request.setPrice(new BigDecimal("49.95"));
        request.setStockQuantity(12);
        request.setCategory("Stationery");
        request.setImageUrl("https://example.com/notebook.jpg");
        request.setActive(true);

        var response = service.createProduct(request);
        assertTrue(Long.parseLong(response.getId()) > 0);
        assertEquals(request.getName(), response.getName());
        assertEquals(request.getDescription(), response.getDescription());
        assertEquals(request.getPrice(), response.getPrice());
        assertEquals(12, response.getStockQuantity());
        assertEquals(request.getCategory(), response.getCategory());
        assertEquals(request.getImageUrl(), response.getImageUrl());
        assertTrue(response.isActive());
    }

    @Test
    void omittedQuantityAndActiveKeepProductDefaults() {
        ProductRequest request = new ProductRequest();
        request.setName("Notebook");
        var response = service.createProduct(request);
        assertEquals(0, response.getStockQuantity());
        assertFalse(response.isActive());
    }
}
