package com.WellDatabaseApp.well_data_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@IdClass(BudgetId.class)
public class Budget {
    @Id
    private String afeNo; //composite key with har
    @Id
    private Integer hari; //Day number
    private LocalDate tanggal;
    private BigDecimal planDailyCost;
    private BigDecimal planCummCost;
    private BigDecimal planPercentReal;
    private BigDecimal actualDailyCost;
    private BigDecimal actualCummCost;
    private BigDecimal actualPercentReal;
}
