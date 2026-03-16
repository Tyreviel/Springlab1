package com.example.springlab1.mapper;

import com.example.springlab1.dto.CreateWineDTO;
import com.example.springlab1.dto.UpdateWineDTO;
import com.example.springlab1.dto.WineDTO;
import com.example.springlab1.model.Wine;
import org.springframework.stereotype.Component;

@Component
public class WineMapper {

    public Wine toEntity(CreateWineDTO dto) {
        Wine wine = new Wine();
        wine.setName(dto.getName());
        wine.setGrapes(dto.getGrapes());
        wine.setVintageYear(dto.getVintageYear());
        wine.setCountry(dto.getCountry());
        wine.setRegion(dto.getRegion());
        wine.setAppellation(dto.getAppellation());
        wine.setProducer(dto.getProducer());
        wine.setCru(dto.getCru());
        return wine;
    }

    public void updateEntity(UpdateWineDTO dto, Wine wine) {
        wine.setName(dto.getName());
        wine.setGrapes(dto.getGrapes());
        wine.setVintageYear(dto.getVintageYear());
        wine.setCountry(dto.getCountry());
        wine.setRegion(dto.getRegion());
        wine.setAppellation(dto.getAppellation());
        wine.setProducer(dto.getProducer());
        wine.setCru(dto.getCru());
    }

    public WineDTO toDTO(Wine wine) {
        WineDTO dto = new WineDTO();
        dto.setId(wine.getId());
        dto.setName(wine.getName());
        dto.setGrapes(wine.getGrapes());
        dto.setVintageYear(wine.getVintageYear());
        dto.setCountry(wine.getCountry());
        dto.setRegion(wine.getRegion());
        dto.setAppellation(wine.getAppellation());
        dto.setProducer(wine.getProducer());
        dto.setCru(wine.getCru());
        return dto;
    }

    // Helper to convert WineDTO to UpdateWineDTO for the update form
    public UpdateWineDTO toUpdateDTO(Wine wine) {
        UpdateWineDTO dto = new UpdateWineDTO();
        dto.setId(wine.getId());
        dto.setName(wine.getName());
        dto.setGrapes(wine.getGrapes());
        dto.setVintageYear(wine.getVintageYear());
        dto.setCountry(wine.getCountry());
        dto.setRegion(wine.getRegion());
        dto.setAppellation(wine.getAppellation());
        dto.setProducer(wine.getProducer());
        dto.setCru(wine.getCru());
        return dto;
    }
}
