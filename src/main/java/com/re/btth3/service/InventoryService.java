package com.re.btth3.service;

import com.re.btth3.dto.InventoryRequest;
import com.re.btth3.entity.Product;
import com.re.btth3.exception.BusinessException;
import com.re.btth3.repository.ProductRepository;
import com.re.btth3.repository.WarehouseKeeperRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {
    private static final long LOW_STOCK_THRESHOLD = 5L;

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    @Transactional
    public Product importStock(InventoryRequest request) {
        validateKeeper(request.keeperId());
        ensureProductExists(request.sku());

        int updated = productRepository.incrementQuantity(request.sku(), request.quantity());
        if (updated == 0) {
            log.warn("Import failed: SKU not found sku={}", request.sku());
            throw new BusinessException("SKU not found: " + request.sku());
        }

        Product product = productRepository.findBySku(request.sku())
                .orElseThrow(() -> new BusinessException("SKU not found: " + request.sku()));
        log.info("Imported stock sku={} quantity={} keeperId={}", request.sku(), request.quantity(), request.keeperId());
        return product;
    }

    @Transactional
    public Product exportStock(InventoryRequest request) {
        validateKeeper(request.keeperId());

        Long currentQuantity = productRepository.findQuantityBySku(request.sku());
        if (currentQuantity == null) {
            log.warn("Export failed: SKU not found sku={}", request.sku());
            throw new BusinessException("SKU not found: " + request.sku());
        }
        if (request.quantity() > currentQuantity) {
            log.warn("Export failed: insufficient stock sku={} requested={} available={}",
                    request.sku(), request.quantity(), currentQuantity);
            throw new BusinessException("Insufficient stock for SKU: " + request.sku());
        }

        int updated = productRepository.decrementQuantity(request.sku(), request.quantity());
        if (updated == 0) {
            log.warn("Export failed: SKU not found sku={}", request.sku());
            throw new BusinessException("SKU not found: " + request.sku());
        }

        Product product = productRepository.findBySku(request.sku())
                .orElseThrow(() -> new BusinessException("SKU not found: " + request.sku()));
        log.info("Exported stock sku={} quantity={} keeperId={}", request.sku(), request.quantity(), request.keeperId());
        return product;
    }

    @Transactional(readOnly = true)
    public List<Product> lowStock() {
        List<Product> products = productRepository.findByQuantityLessThan(LOW_STOCK_THRESHOLD);
        log.info("Low stock check returned {} items", products.size());
        return products;
    }

    private void validateKeeper(Long keeperId) {
        if (!warehouseKeeperRepository.existsById(keeperId)) {
            log.warn("Keeper not found id={}", keeperId);
            throw new BusinessException("Keeper not found: " + keeperId);
        }
    }

    private void ensureProductExists(String sku) {
        if (!productRepository.existsBySku(sku)) {
            log.warn("SKU not found sku={}", sku);
            throw new BusinessException("SKU not found: " + sku);
        }
    }
}

