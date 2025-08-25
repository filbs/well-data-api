package com.WellDatabaseApp.well_data_api.repository;

import com.WellDatabaseApp.well_data_api.entity.Budget;
import com.WellDatabaseApp.well_data_api.entity.BudgetId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget, BudgetId> {
    Optional<Budget> findTopByAfeNoOrderByHariDesc(String afeNo);
}
