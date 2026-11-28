package com.agrismart.farm.controller;


import com.agrismart.farm.entity.Farm;
import com.agrismart.farm.service.FarmService;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class FarmController {

    private final FarmService farmService;

    public FarmController(FarmService farmService) {
        this.farmService = farmService;
    }

    // ==============================
    // WEB PAGE
    // ==============================

    @GetMapping("/farms")
    public String farmsPage(Model model) {

        List<Farm> farms = farmService.getAllFarms();

        model.addAttribute("farms", farms);
        model.addAttribute("farm", new Farm());

        return "farms";
    }

    // ==============================
    // ADD FARM
    // ==============================

    @PostMapping("/farms/add")
    public String addFarm(@ModelAttribute Farm farm) {

        farmService.addFarm(farm);

        return "redirect:/farms";
    }

    // ==============================
    // DELETE FARM
    // ==============================

    @GetMapping("/farms/delete/{id}")
    public String deleteFarm(@PathVariable Long id) {

        farmService.deleteFarm(id);

        return "redirect:/farms";
    }

    // ==============================
    // REST API - GET ALL
    // ==============================

    @GetMapping("/api/farms")
    @ResponseBody
    public List<Farm> getAllFarms() {

        return farmService.getAllFarms();
    }

    // ==============================
    // REST API - GET BY ID
    // ==============================

    @GetMapping("/api/farms/{id}")
    @ResponseBody
    public ResponseEntity<Farm> getFarmById(
            @PathVariable Long id) {

        return farmService.getFarmById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ==============================
    // REST API - ADD
    // ==============================

    @PostMapping("/api/farms")
    @ResponseBody
    public Farm createFarm(@RequestBody Farm farm) {

        return farmService.addFarm(farm);
    }

    // ==============================
    // REST API - UPDATE
    // ==============================

    @PutMapping("/api/farms/{id}")
    @ResponseBody
    public ResponseEntity<Farm> updateFarm(
            @PathVariable Long id,
            @RequestBody Farm farm) {

        try {

            Farm updatedFarm =
                    farmService.updateFarm(id, farm);

            return ResponseEntity.ok(updatedFarm);

        } catch (RuntimeException e) {

            return ResponseEntity.notFound().build();
        }
    }

    // ==============================
    // REST API - DELETE
    // ==============================

    @DeleteMapping("/api/farms/{id}")
    @ResponseBody
    public ResponseEntity<Void> deleteFarmApi(
            @PathVariable Long id) {

        try {

            farmService.deleteFarm(id);

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {

            return ResponseEntity.notFound().build();
        }
    }
}