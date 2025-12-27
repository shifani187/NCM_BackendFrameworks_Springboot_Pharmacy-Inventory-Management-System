package com.examly.springapp.service;

import com.examly.springapp.model.StockEntry;
import java.util.List;

public interface StockEntryService {
    StockEntry addStockEntry(StockEntry stockEntry);
    List<StockEntry> getAllStockEntries();
    StockEntry getStockEntryById(Long id);
}
