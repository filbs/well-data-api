package com.WellDatabaseApp.well_data_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class GeneralData {
    @Id
    private String afeNo; //AFE NO. as primary key
    private String wellName;
    private String location;
    private String fieldStructure;
    private BigDecimal surfaceCoordE;
    private BigDecimal surfaceCoordN;
    private BigDecimal subSurfaceCoordE;
    private BigDecimal subSurfaceCoordN;
    private BigDecimal elevation;
    private String wellType;
    private String projectType;
    private BigDecimal plannedTotalDepth;
    private String rigOwnerName;
    private BigDecimal tinggiRigFloor;
    private LocalDateTime spudDate;
    private LocalDateTime releaseDate;
    private BigDecimal afeBudget;
    @Transient
    private BigDecimal engEstimateActual; //Derived from Budget.actualCummCost
    @Transient
    private BigDecimal percentage; //Derived from Budget.actualPercentReal
}
