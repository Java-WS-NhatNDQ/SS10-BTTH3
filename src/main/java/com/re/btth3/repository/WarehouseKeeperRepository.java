package com.re.btth3.repository;

import com.re.btth3.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
    boolean existsByStaffCode(String staffCode);
}

