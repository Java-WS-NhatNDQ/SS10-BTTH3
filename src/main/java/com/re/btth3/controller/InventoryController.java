package com.re.btth3.controller;

import com.re.btth3.dto.InventoryRequest;
import com.re.btth3.entity.Product;
import com.re.btth3.service.InventoryService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/import")
    public Product importStock(@Valid @RequestBody InventoryRequest request) {
        return inventoryService.importStock(request);
    }

    @PostMapping("/export")
    public Product exportStock(@Valid @RequestBody InventoryRequest request) {
        return inventoryService.exportStock(request);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {
        return inventoryService.lowStock();
    }
}

