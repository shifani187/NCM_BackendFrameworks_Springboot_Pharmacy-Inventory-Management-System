package com.examly.springapp.controller;

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.service.StockEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stockentries")
public class StockEntryController {

    @Autowired
    private StockEntryService stockEntryService;

    @PostMapping
    public ResponseEntity<StockEntry> addStockEntry(@RequestBody StockEntry stockEntry) {
        StockEntry saved = stockEntryService.addStockEntry(stockEntry);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StockEntry>> getAllStockEntries() {
        List<StockEntry> stockEntries = stockEntryService.getAllStockEntries();
        return new ResponseEntity<>(stockEntries, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public StockEntry getStockEntryById(@PathVariable Long id) {
        return stockEntryService.getStockEntryById(id);
    }
    
}
