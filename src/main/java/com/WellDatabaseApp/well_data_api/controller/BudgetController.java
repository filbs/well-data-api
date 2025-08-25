package com.WellDatabaseApp.well_data_api.controller;


import com.WellDatabaseApp.well_data_api.entity.Budget;
import com.WellDatabaseApp.well_data_api.entity.BudgetMetadata;
import com.WellDatabaseApp.well_data_api.repository.BudgetMetadataRepository;
import com.WellDatabaseApp.well_data_api.repository.BudgetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BudgetController {
    @Autowired
    private BudgetRepository budgetRepository;
    @Autowired
    private BudgetMetadataRepository budgetMetadataRepository;

    @PostMapping("/budget")
    public Budget createBudget(@RequestBody Budget budget) {
        return budgetRepository.save(budget);
    }

    @GetMapping("/budget")
    public List<Budget> getBudget() {
        return budgetRepository.findAll();
    }

    @PostMapping("/budget-metadata")
    public BudgetMetadata createBudgetMetadata(@RequestBody BudgetMetadata metadata) {
        return budgetMetadataRepository.save(metadata);
    }

    @GetMapping("/budget-metadata")
    public List<BudgetMetadata> getBudgetMetadata() {
        return budgetMetadataRepository.findAll();
    }

}
