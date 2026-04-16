package com.example.earthquake_codeit.Dto;

import lombok.Data;

@Data
public class EarthquakeDto {
    private String id;
    private PropertiesDto properties;
    private GeometryDto geometry;
}
