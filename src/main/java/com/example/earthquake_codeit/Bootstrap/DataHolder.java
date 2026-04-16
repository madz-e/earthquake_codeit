package com.example.earthquake_codeit.Bootstrap;

import com.example.earthquake_codeit.Service.EarthquakeService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataHolder {
    private final EarthquakeService earthquakeService;

    public DataHolder(EarthquakeService earthquakeService) {
        this.earthquakeService = earthquakeService;
    }

    @PostConstruct
    public void init(){
            this.earthquakeService.refreshData();
    }
}
