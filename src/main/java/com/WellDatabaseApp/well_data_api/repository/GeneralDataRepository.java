package com.WellDatabaseApp.well_data_api.repository;

import com.WellDatabaseApp.well_data_api.entity.GeneralData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeneralDataRepository extends JpaRepository<GeneralData, String> {
}
