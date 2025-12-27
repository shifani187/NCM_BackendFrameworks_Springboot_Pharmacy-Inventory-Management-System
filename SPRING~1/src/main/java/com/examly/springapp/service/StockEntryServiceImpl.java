package com.examly.springapp.service;

import com.examly.springapp.model.StockEntry;
import com.examly.springapp.repository.StockEntryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StockEntryServiceImpl implements StockEntryService {

    @Autowired
    private StockEntryRepo stockEntryRepository;

    @Override
    public StockEntry addStockEntry(StockEntry stockEntry) {
        return stockEntryRepository.save(stockEntry);
    }

    @Override
    public List<StockEntry> getAllStockEntries() {
        return stockEntryRepository.findAll();
    }

    @Override
    public StockEntry getStockEntryById(Long id) {
        return stockEntryRepository.findById(id).orElseThrow();
    }
}
