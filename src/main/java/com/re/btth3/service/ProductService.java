package com.re.btth3.service;

import com.re.btth3.dto.CreateProductRequest;
import com.re.btth3.entity.Product;
import com.re.btth3.exception.BusinessException;
import com.re.btth3.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    @Transactional
    public Product createProduct(CreateProductRequest request) {
        if (productRepository.existsBySku(request.sku())) {
            throw new BusinessException("SKU already exists: " + request.sku());
        }

        Product product = new Product();
        product.setName(request.name());
        product.setQuantity(request.quantity());
        product.setSku(request.sku());

        Product saved = productRepository.save(product);
        log.info("Created product sku={} quantity={}", saved.getSku(), saved.getQuantity());
        return saved;
    }
}

