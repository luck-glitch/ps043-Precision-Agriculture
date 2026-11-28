package com.agrismart.farm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.agrismart.farm.entity.Crop;
import com.agrismart.farm.service.CropService;

@Controller
public class CropController {

    private final CropService cropService;

    public CropController(CropService cropService) {
        this.cropService = cropService;
    }

    // Open My Crops page
    @GetMapping("/crops")
    public String showCropsPage(Model model) {
        model.addAttribute("crops", cropService.getAllCrops());
        return "crops";
    }

    // Add Crop
    @PostMapping("/api/crops")
    @ResponseBody
    public ResponseEntity<Crop> addCrop(@RequestBody Crop crop) {
        Crop savedCrop = cropService.addCrop(crop);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCrop);
    }

    // Get All Crops
    @GetMapping("/api/crops")
    @ResponseBody
    public List<Crop> getAllCrops() {
        return cropService.getAllCrops();
    }

    // Get Crop By ID
    @GetMapping("/api/crops/{id}")
    @ResponseBody
    public ResponseEntity<Crop> getCropById(@PathVariable Long id) {

        Crop crop = cropService.getCropById(id);

        if (crop == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(crop);
    }

    // Get Crops By Farm ID
    @GetMapping("/api/crops/farm/{farmId}")
    @ResponseBody
    public List<Crop> getCropsByFarmId(@PathVariable Long farmId) {
        return cropService.getCropsByFarmId(farmId);
    }

    // Update Crop
    @PutMapping("/api/crops/{id}")
    @ResponseBody
    public ResponseEntity<Crop> updateCrop(
            @PathVariable Long id,
            @RequestBody Crop crop) {

        Crop updatedCrop = cropService.updateCrop(id, crop);

        if (updatedCrop == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedCrop);
    }

    // Delete Crop
    @DeleteMapping("/api/crops/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteCrop(@PathVariable Long id) {

        cropService.deleteCrop(id);

        return ResponseEntity.noContent().build();
    }
}