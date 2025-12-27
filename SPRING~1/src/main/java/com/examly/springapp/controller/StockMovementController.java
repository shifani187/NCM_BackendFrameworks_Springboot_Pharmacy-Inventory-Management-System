package com.examly.springapp.controller;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.service.StockMovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stockmovements")
public class StockMovementController {

    @Autowired
    private StockMovementService stockMovementService;

    @PostMapping
    public ResponseEntity<StockMovement> addStockMovement(@RequestBody StockMovement stockMovement) {
        StockMovement saved = stockMovementService.addStockMovement(stockMovement);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<StockMovement>> getAllStockMovements() {
        List<StockMovement> stockMovements = stockMovementService.getAllStockMovements();
        return new ResponseEntity<>(stockMovements, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public StockMovement getStockMovementById(@PathVariable Long id) {
        return stockMovementService.getStockMovementById(id);
    }
}
