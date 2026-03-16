package com.example.springlab1.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "wines")
public class Wine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Grape(s) cannot be blank")
    private String grapes;

    @NotNull(message = "Year is required")
    @Min(value = 1800, message = "Year must be at least 1800")
    private Integer year;

    @NotBlank(message = "Country cannot be blank")
    private String country;

    @NotBlank(message = "Region cannot be blank")
    private String region;

    @NotBlank(message = "Producer cannot be blank")
    private String producer;

    private String cru;

    // Constructors
    public Wine() {}

    public Wine(String grapes, Integer year, String country, String region, String producer, String cru) {
        this.grapes = grapes;
        this.year = year;
        this.country = country;
        this.region = region;
        this.producer = producer;
        this.cru = cru;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGrapes() {
        return grapes;
    }

    public void setGrapes(String grapes) {
        this.grapes = grapes;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getProducer() {
        return producer;
    }

    public void setProducer(String producer) {
        this.producer = producer;
    }

    public String getCru() {
        return cru;
    }

    public void setCru(String cru) {
        this.cru = cru;
    }
}
