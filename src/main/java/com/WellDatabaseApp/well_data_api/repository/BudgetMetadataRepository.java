package com.WellDatabaseApp.well_data_api.repository;

import com.WellDatabaseApp.well_data_api.entity.BudgetMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetMetadataRepository extends JpaRepository<BudgetMetadata, String> {
}
