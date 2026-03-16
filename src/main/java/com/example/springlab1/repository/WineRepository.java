package com.example.springlab1.repository;

import com.example.springlab1.model.Wine;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WineRepository extends JpaRepository<Wine, Long>, ListCrudRepository<Wine, Long> {
    
    // Custom search methods
    Page<Wine> findByCountryContainingIgnoreCaseOrProducerContainingIgnoreCaseOrGrapesContainingIgnoreCaseOrAppellationContainingIgnoreCaseOrNameContainingIgnoreCase(
            String country, String producer, String grapes, String appellation, String name, Pageable pageable);
            
    List<Wine> findByVintageYear(Integer vintageYear);
    List<Wine> findByCountryIgnoreCase(String country);
}
