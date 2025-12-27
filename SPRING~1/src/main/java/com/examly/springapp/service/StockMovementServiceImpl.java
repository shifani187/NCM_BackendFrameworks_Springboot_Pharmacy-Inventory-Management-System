package com.examly.springapp.service;

import com.examly.springapp.model.StockMovement;
import com.examly.springapp.repository.StockMovementRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StockMovementServiceImpl implements StockMovementService {

    @Autowired
    private StockMovementRepo stockMovementRepository;

    @Override
    public StockMovement addStockMovement(StockMovement stockMovement) {
        return stockMovementRepository.save(stockMovement);
    }

    @Override
    public List<StockMovement> getAllStockMovements() {
        return stockMovementRepository.findAll();
    }

    @Override
    public StockMovement getStockMovementById(Long id) {
        return stockMovementRepository.findById(id).orElseThrow();
    }
}
