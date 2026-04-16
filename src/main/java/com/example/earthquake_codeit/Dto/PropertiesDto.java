package com.example.earthquake_codeit.Dto;

import lombok.Data;

@Data
public class PropertiesDto {
    private Float mag;
    private String magType;
    private String place;
    private String title;
    private Long time;
}
