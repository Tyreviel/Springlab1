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

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Grape(s) cannot be blank")
    private String grapes;

    @NotNull(message = "Year is required")
    @Min(value = 1800, message = "Year must be at least 1800")
    @Column(name = "vintage_year")
    private Integer vintageYear;

    @NotBlank(message = "Country cannot be blank")
    private String country;

    @NotBlank(message = "Region cannot be blank")
    private String region;

    private String appellation;

    @NotBlank(message = "Producer cannot be blank")
    private String producer;

    private String cru;

    // Constructors
    public Wine() {}

    public Wine(String name, String grapes, Integer vintageYear, String country, String region, String appellation, String producer, String cru) {
        this.name = name;
        this.grapes = grapes;
        this.vintageYear = vintageYear;
        this.country = country;
        this.region = region;
        this.appellation = appellation;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGrapes() {
        return grapes;
    }

    public void setGrapes(String grapes) {
        this.grapes = grapes;
    }

    public Integer getVintageYear() {
        return vintageYear;
    }

    public void setVintageYear(Integer vintageYear) {
        this.vintageYear = vintageYear;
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

    public String getAppellation() {
        return appellation;
    }

    public void setAppellation(String appellation) {
        this.appellation = appellation;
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
