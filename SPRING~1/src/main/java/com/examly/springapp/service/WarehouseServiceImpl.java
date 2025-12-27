package com.examly.springapp.service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepo warehouseRepository;

    @Override
    public Warehouse addWarehouse(Warehouse warehouse) {
        return warehouseRepository.save(warehouse);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepository.findAll();
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
        return warehouseRepository.findById(id).orElseThrow();
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse existing = getWarehouseById(id);
        existing.setName(warehouse.getName());
        existing.setLocation(warehouse.getLocation());
        return warehouseRepository.save(existing);
    }

    @Override
    public List<Warehouse> getWarehousesByLocation(String location) {
        return warehouseRepository.findByLocation(location);
    }

    @Override
    public List<Warehouse> getWarehousesByLocationAndName(String location, String name) {
        return warehouseRepository.findByLocationAndName(location, name);
    }
}
