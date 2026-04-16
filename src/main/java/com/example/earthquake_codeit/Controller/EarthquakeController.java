package com.example.earthquake_codeit.Controller;

import com.example.earthquake_codeit.Model.Earthquake;
import com.example.earthquake_codeit.Service.EarthquakeService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/earthquakes")
public class EarthquakeController {

    private final EarthquakeService earthquakeService;

    public EarthquakeController(EarthquakeService earthquakeService) {
        this.earthquakeService = earthquakeService;
    }

    @GetMapping 
    public Page<Earthquake> findAll(
            @RequestParam(defaultValue = "2.0") Float minMagnitude,
            @RequestParam(required = false) Long afterTime,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
            ){
        return this.earthquakeService.findPage(minMagnitude,afterTime,pageNum,pageSize);
    }

    @GetMapping("/{id}")
    public Earthquake findById(@PathVariable String id) {
        return this.earthquakeService.findById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void deleteEarthquake(@PathVariable String id){
        if (this.earthquakeService.findById(id).isPresent()){
            this.earthquakeService.deleteById(id);
        }
    }

    @PostMapping("/refresh")
    public void refresh(){
        this.earthquakeService.refreshData();
    }
}
