package com.example.springlab1.dto;

public class WineDTO {

    private Long id;
    private String name;
    private String grapes;
    private Integer vintageYear;
    private String country;
    private String region;
    private String appellation;
    private String producer;
    private String cru;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGrapes() { return grapes; }
    public void setGrapes(String grapes) { this.grapes = grapes; }

    public Integer getVintageYear() { return vintageYear; }
    public void setVintageYear(Integer vintageYear) { this.vintageYear = vintageYear; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getAppellation() { return appellation; }
    public void setAppellation(String appellation) { this.appellation = appellation; }

    public String getProducer() { return producer; }
    public void setProducer(String producer) { this.producer = producer; }

    public String getCru() { return cru; }
    public void setCru(String cru) { this.cru = cru; }
}
