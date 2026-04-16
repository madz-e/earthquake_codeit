package com.example.earthquake_codeit.Model;

import com.example.earthquake_codeit.Dto.EarthquakeDto;
import lombok.Data;

import java.util.List;

@Data
public class EarthquakeCollection {
    private List<EarthquakeDto> features;
}
