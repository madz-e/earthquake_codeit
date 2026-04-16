package com.example.earthquake_codeit.Service;

import com.example.earthquake_codeit.Model.Earthquake;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface EarthquakeService {
    List<Earthquake> findAll();
    Page<Earthquake> findPage(float minMagnitude, Long afterTime, Integer pageNum, Integer pageSize);
    void deleteById(String id);
    Optional<Earthquake> findById(String id);
    void refreshData();

}
