package com.examly.springapp.service;

import com.examly.springapp.model.StockMovement;
import java.util.List;

public interface StockMovementService {
    StockMovement addStockMovement(StockMovement stockMovement);
    List<StockMovement> getAllStockMovements();
    StockMovement getStockMovementById(Long id);
}
