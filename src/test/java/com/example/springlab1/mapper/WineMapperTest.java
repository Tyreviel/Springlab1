package com.example.springlab1.mapper;

import com.example.springlab1.dto.CreateWineDTO;
import com.example.springlab1.dto.UpdateWineDTO;
import com.example.springlab1.dto.WineDTO;
import com.example.springlab1.model.Wine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WineMapperTest {

    private WineMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new WineMapper();
    }

    @Test
    void toEntity_shouldMapAllFields() {
        CreateWineDTO dto = new CreateWineDTO();
        dto.setName("Hermitage Rouge");
        dto.setGrapes("Syrah");
        dto.setVintageYear(2019);
        dto.setCountry("France");
        dto.setRegion("Rhone");
        dto.setAppellation("Hermitage");
        dto.setProducer("Guigal");
        dto.setCru("Hermitage");

        Wine entity = mapper.toEntity(dto);

        assertNotNull(entity);
        assertEquals(dto.getName(), entity.getName());
        assertEquals(dto.getGrapes(), entity.getGrapes());
        assertEquals(dto.getVintageYear(), entity.getVintageYear());
        assertEquals(dto.getCountry(), entity.getCountry());
        assertEquals(dto.getRegion(), entity.getRegion());
        assertEquals(dto.getAppellation(), entity.getAppellation());
        assertEquals(dto.getProducer(), entity.getProducer());
        assertEquals(dto.getCru(), entity.getCru());
    }

    @Test
    void toDTO_shouldMapAllFields() {
        Wine wine = new Wine("Barbaresco", "Nebbiolo", 2017, "Italy", "Piedmont", "Barbaresco DOCG", "Gaja", "Barbaresco");
        wine.setId(1L);

        WineDTO dto = mapper.toDTO(wine);

        assertNotNull(dto);
        assertEquals(wine.getId(), dto.getId());
        assertEquals(wine.getName(), dto.getName());
        assertEquals(wine.getGrapes(), dto.getGrapes());
        assertEquals(wine.getVintageYear(), dto.getVintageYear());
        assertEquals(wine.getCountry(), dto.getCountry());
        assertEquals(wine.getRegion(), dto.getRegion());
        assertEquals(wine.getAppellation(), dto.getAppellation());
        assertEquals(wine.getProducer(), dto.getProducer());
        assertEquals(wine.getCru(), dto.getCru());
    }

    @Test
    void updateEntity_shouldUpdateExistingEntityFields() {
        Wine wine = new Wine("Corton-Charlemagne", "Chardonnay", 2020, "France", "Burgundy", "Chablis Grand Cru", "Latour", "Corton");
        wine.setId(1L);
        UpdateWineDTO updateDTO = new UpdateWineDTO();
        updateDTO.setId(1L);
        updateDTO.setName("Savigny-lès-Beaune");
        updateDTO.setGrapes("Pinot Noir");
        updateDTO.setVintageYear(2021);
        updateDTO.setCountry("USA");
        updateDTO.setRegion("Oregon");
        updateDTO.setAppellation("Willamette Valley");
        updateDTO.setProducer("Ken Wright");
        updateDTO.setCru(null);

        mapper.updateEntity(updateDTO, wine);

        assertEquals(1L, wine.getId()); // ID should not change
        assertEquals("Savigny-lès-Beaune", wine.getName());
        assertEquals("Pinot Noir", wine.getGrapes());
        assertEquals(2021, wine.getVintageYear());
        assertEquals("USA", wine.getCountry());
        assertEquals("Oregon", wine.getRegion());
        assertEquals("Willamette Valley", wine.getAppellation());
        assertEquals("Ken Wright", wine.getProducer());
        assertNull(wine.getCru());
    }
}
