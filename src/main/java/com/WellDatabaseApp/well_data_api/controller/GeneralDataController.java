package com.WellDatabaseApp.well_data_api.controller;

import com.WellDatabaseApp.well_data_api.entity.Budget;
import com.WellDatabaseApp.well_data_api.repository.BudgetRepository;
import com.WellDatabaseApp.well_data_api.entity.GeneralData;
import com.WellDatabaseApp.well_data_api.repository.GeneralDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class GeneralDataController {
    @Autowired
    private GeneralDataRepository generalDataRepository;
    @Autowired
    private BudgetRepository budgetRepository;

    @PostMapping("/general-data")
    public GeneralData createGeneralData(@RequestBody GeneralData generalData) {
        return generalDataRepository.save(generalData);
    }

    @GetMapping("/general-data")
    public List<GeneralData> getGeneralData() {
        List<GeneralData> data = generalDataRepository.findAll();
        //add derived fields (ENG. ESTIMATE ACTUAL, PERCENTAGE)
        for (GeneralData item : data) {
            Optional<Budget> latestBudget = budgetRepository.findTopByAfeNoOrderByHariDesc(item.getAfeNo());
            if (latestBudget.isPresent()) {
                item.setEngEstimateActual(latestBudget.get().getActualCummCost());
                item.setPercentage(latestBudget.get().getActualPercentReal());
            }
        }
        return data;
    }

}
