package com.agrismart.farm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.agrismart.farm.entity.Crop;

public interface CropRepository extends JpaRepository<Crop, Long> {

    List<Crop> findByFarmId(Long farmId);

}