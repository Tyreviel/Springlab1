package com.example.springlab1.service;

import com.example.springlab1.dto.CreateWineDTO;
import com.example.springlab1.dto.UpdateWineDTO;
import com.example.springlab1.dto.WineDTO;
import com.example.springlab1.exception.ResourceNotFoundException;
import com.example.springlab1.mapper.WineMapper;
import com.example.springlab1.model.Wine;
import com.example.springlab1.repository.WineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class WineService {

    private final WineRepository wineRepository;
    private final WineMapper wineMapper;

    @Autowired
    public WineService(WineRepository wineRepository, WineMapper wineMapper) {
        this.wineRepository = wineRepository;
        this.wineMapper = wineMapper;
    }

    public Page<WineDTO> findAll(Pageable pageable) {
        return wineRepository.findAll(pageable).map(wineMapper::toDTO);
    }

    public Page<WineDTO> search(String query, Pageable pageable) {
        if (query == null || query.trim().isEmpty()) {
            return findAll(pageable);
        }
        return wineRepository.findByCountryContainingIgnoreCaseOrProducerContainingIgnoreCaseOrGrapesContainingIgnoreCaseOrAppellationContainingIgnoreCaseOrNameContainingIgnoreCase(
                query, query, query, query, query, pageable).map(wineMapper::toDTO);
    }

    @Transactional
    public WineDTO create(CreateWineDTO createDTO) {
        Wine wine = wineMapper.toEntity(createDTO);
        wine = wineRepository.save(wine);
        return wineMapper.toDTO(wine);
    }

    @Transactional
    public WineDTO update(UpdateWineDTO updateDTO) {
        return wineRepository.findById(updateDTO.getId()).map(existingWine -> {
            wineMapper.updateEntity(updateDTO, existingWine);
            return wineMapper.toDTO(wineRepository.save(existingWine));
        }).orElseThrow(() -> new ResourceNotFoundException("Wine with ID " + updateDTO.getId() + " not found"));
    }

    public Optional<WineDTO> findById(Long id) {
        return wineRepository.findById(id).map(wineMapper::toDTO);
    }

    public Optional<UpdateWineDTO> findForUpdate(Long id) {
        return wineRepository.findById(id).map(wineMapper::toUpdateDTO);
    }

    @Transactional
    public void deleteById(Long id) {
        if (!wineRepository.existsById(id)) {
            throw new ResourceNotFoundException("Wine with ID " + id + " not found");
        }
        wineRepository.deleteById(id);
    }
}
