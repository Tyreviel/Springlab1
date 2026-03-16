package com.example.springlab1.service;

import com.example.springlab1.dto.CreateWineDTO;
import com.example.springlab1.dto.UpdateWineDTO;
import com.example.springlab1.dto.WineDTO;
import com.example.springlab1.exception.ResourceNotFoundException;
import com.example.springlab1.mapper.WineMapper;
import com.example.springlab1.model.Wine;
import com.example.springlab1.repository.WineRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WineServiceTest {

    @Mock
    private WineRepository wineRepository;

    private WineMapper wineMapper = new WineMapper(); // Use real mapper

    private WineService wineService;

    private Wine wine;

    @BeforeEach
    void setUp() {
        wineService = new WineService(wineRepository, wineMapper);
        wine = new Wine("Adrianna Vineyard", "Malbec", 2019, "Argentina", "Mendoza", "Valle de Uco", "Catena", "Adrianna");
        wine.setId(1L);
    }

    @Test
    void findAll_shouldReturnMappedPage() {
        PageRequest pageRequest = PageRequest.of(0, 10);
        Page<Wine> winePage = new PageImpl<>(List.of(wine));
        when(wineRepository.findAll(pageRequest)).thenReturn(winePage);

        Page<WineDTO> result = wineService.findAll(pageRequest);

        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals("Adrianna Vineyard", result.getContent().get(0).getName());
        assertEquals("Malbec", result.getContent().get(0).getGrapes());
    }

    @Test
    void create_shouldSaveAndReturnDTO() {
        CreateWineDTO createDTO = new CreateWineDTO();
        createDTO.setName("Adrianna Vineyard");
        createDTO.setGrapes("Malbec");
        createDTO.setVintageYear(2019);
        createDTO.setCountry("Argentina");
        createDTO.setRegion("Mendoza");
        createDTO.setAppellation("Valle de Uco");
        createDTO.setProducer("Catena");
        
        when(wineRepository.save(any(Wine.class))).thenReturn(wine);

        WineDTO result = wineService.create(createDTO);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Adrianna Vineyard", result.getName());
        verify(wineRepository).save(any(Wine.class));
    }

    @Test
    void update_shouldUpdateExistingWine() {
        UpdateWineDTO updateDTO = new UpdateWineDTO();
        updateDTO.setId(1L);
        updateDTO.setName("Adrianna Vineyard Updated");
        updateDTO.setGrapes("Malbec Updated");
        updateDTO.setVintageYear(2019);
        updateDTO.setCountry("Argentina");
        updateDTO.setRegion("Mendoza");
        updateDTO.setAppellation("Valle de Uco Updated");
        updateDTO.setProducer("Catena");

        when(wineRepository.findById(1L)).thenReturn(Optional.of(wine));
        when(wineRepository.save(wine)).thenReturn(wine);

        WineDTO result = wineService.update(updateDTO);

        assertNotNull(result);
        assertEquals("Adrianna Vineyard Updated", result.getName());
        assertEquals("Malbec Updated", result.getGrapes());
    }

    @Test
    void update_shouldThrowExceptionWhenNotFound() {
        UpdateWineDTO updateDTO = new UpdateWineDTO();
        updateDTO.setId(1L);
        when(wineRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> wineService.update(updateDTO));
    }

    @Test
    void deleteById_shouldThrowExceptionWhenNotFound() {
        when(wineRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> wineService.deleteById(1L));
    }

    @Test
    void deleteById_shouldCallRepository() {
        when(wineRepository.existsById(1L)).thenReturn(true);

        wineService.deleteById(1L);

        verify(wineRepository).deleteById(1L);
    }
}
