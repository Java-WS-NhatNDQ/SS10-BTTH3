package com.re.btth3.service;

import com.re.btth3.dto.CreateKeeperRequest;
import com.re.btth3.entity.WarehouseKeeper;
import com.re.btth3.exception.BusinessException;
import com.re.btth3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class WarehouseKeeperService {
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    @Transactional
    public WarehouseKeeper createKeeper(CreateKeeperRequest request) {
        if (warehouseKeeperRepository.existsByStaffCode(request.staffCode())) {
            throw new BusinessException("Staff code already exists: " + request.staffCode());
        }

        WarehouseKeeper keeper = new WarehouseKeeper();
        keeper.setFullName(request.fullName());
        keeper.setStaffCode(request.staffCode());

        WarehouseKeeper saved = warehouseKeeperRepository.save(keeper);
        log.info("Created keeper id={} staffCode={}", saved.getId(), saved.getStaffCode());
        return saved;
    }
}

