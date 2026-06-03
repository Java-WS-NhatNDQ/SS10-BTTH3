package com.re.btth3.controller;

import com.re.btth3.dto.CreateKeeperRequest;
import com.re.btth3.entity.WarehouseKeeper;
import com.re.btth3.service.WarehouseKeeperService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {
    private final WarehouseKeeperService warehouseKeeperService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WarehouseKeeper create(@Valid @RequestBody CreateKeeperRequest request) {
        return warehouseKeeperService.createKeeper(request);
    }
}

