package com.WellDatabaseApp.well_data_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
public class BudgetMetadata {
    @Id
    private String afeNo;
    private BigDecimal budget;
    private LocalDate spudDate;
}
