package com.codemonk.ecom_application;

import com.codemonk.ecom_application.model.Product;
import com.codemonk.ecom_application.repository.ProductRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ProductRepositoryTests {
    @Autowired ProductRepository repository;
    @Autowired EntityManager entityManager;

    @Test
    void savesAndReloadsProduct() {
        Product product = new Product();
        product.setName("Notebook");
        product.setDescription("A5 lined notebook");
        product.setPrice(new BigDecimal("149.95"));
        product.setStockQuantity(12);
        product.setCategory("Stationery");
        product.setImageUrl("https://example.com/notebook.jpg");
        product.setActive(true);

        repository.saveAndFlush(product);
        assertNotNull(product.getId());
        entityManager.clear();

        Product saved = repository.findById(product.getId()).orElseThrow();
        assertEquals(product.getName(), saved.getName());
        assertEquals(product.getDescription(), saved.getDescription());
        assertEquals(product.getPrice(), saved.getPrice());
        assertEquals(12, saved.getStockQuantity());
        assertEquals(product.getCategory(), saved.getCategory());
        assertEquals(product.getImageUrl(), saved.getImageUrl());
        assertTrue(saved.isActive());
        assertNotNull(saved.getCreatedAt());
        assertNotNull(saved.getUpdatedAt());
    }
}
