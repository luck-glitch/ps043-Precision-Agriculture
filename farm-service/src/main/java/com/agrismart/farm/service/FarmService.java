package com.agrismart.farm.service;



import com.agrismart.farm.entity.Farm;
import com.agrismart.farm.repository.FarmRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FarmService {

    private final FarmRepository farmRepository;

    public FarmService(FarmRepository farmRepository) {
        this.farmRepository = farmRepository;
    }

    // Add farm
    public Farm addFarm(Farm farm) {
        return farmRepository.save(farm);
    }

    // Get all farms
    public List<Farm> getAllFarms() {
        return farmRepository.findAll();
    }

    // Get farm by ID
    public Optional<Farm> getFarmById(Long id) {
        return farmRepository.findById(id);
    }

    // Update farm
    public Farm updateFarm(Long id, Farm updatedFarm) {

        Farm existingFarm = farmRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Farm not found with ID: " + id));

        existingFarm.setFarmName(updatedFarm.getFarmName());
        existingFarm.setLocation(updatedFarm.getLocation());
        existingFarm.setArea(updatedFarm.getArea());
        existingFarm.setSoilType(updatedFarm.getSoilType());
        existingFarm.setCropName(updatedFarm.getCropName());
        existingFarm.setIrrigationType(updatedFarm.getIrrigationType());

        return farmRepository.save(existingFarm);
    }

    // Delete farm
    public void deleteFarm(Long id) {

        if (!farmRepository.existsById(id)) {
            throw new RuntimeException("Farm not found with ID: " + id);
        }

        farmRepository.deleteById(id);
    }
}