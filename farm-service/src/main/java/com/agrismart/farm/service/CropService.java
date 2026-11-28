package com.agrismart.farm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.agrismart.farm.entity.Crop;
import com.agrismart.farm.repository.CropRepository;

@Service
public class CropService {

    private final CropRepository cropRepository;

    public CropService(CropRepository cropRepository) {
        this.cropRepository = cropRepository;
    }

    public Crop addCrop(Crop crop) {
        return cropRepository.save(crop);
    }

    public List<Crop> getAllCrops() {
        return cropRepository.findAll();
    }

    public Crop getCropById(Long id) {
        return cropRepository.findById(id).orElse(null);
    }

    public List<Crop> getCropsByFarmId(Long farmId) {
        return cropRepository.findByFarmId(farmId);
    }

    public Crop updateCrop(Long id, Crop crop) {

        Crop existingCrop = cropRepository.findById(id).orElse(null);

        if (existingCrop == null) {
            return null;
        }

        existingCrop.setFarmId(crop.getFarmId());
        existingCrop.setCropName(crop.getCropName());
        existingCrop.setVariety(crop.getVariety());
        existingCrop.setSowingDate(crop.getSowingDate());
        existingCrop.setExpectedHarvestDate(crop.getExpectedHarvestDate());
        existingCrop.setFarmArea(crop.getFarmArea());
        existingCrop.setSoilType(crop.getSoilType());
        existingCrop.setGrowthStage(crop.getGrowthStage());

        return cropRepository.save(existingCrop);
    }

    public void deleteCrop(Long id) {
        cropRepository.deleteById(id);
    }
}