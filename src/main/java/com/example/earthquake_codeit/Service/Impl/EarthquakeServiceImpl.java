package com.example.earthquake_codeit.Service.Impl;

import com.example.earthquake_codeit.Dto.EarthquakeDto;
import com.example.earthquake_codeit.Model.Earthquake;
import com.example.earthquake_codeit.Model.EarthquakeCollection;
import com.example.earthquake_codeit.Model.Exceptions.ApiUnavailableException;
import com.example.earthquake_codeit.Model.Exceptions.DatabaseException;
import com.example.earthquake_codeit.Model.Exceptions.InvalidApiResponseException;
import com.example.earthquake_codeit.Repo.EarthquakeRepository;
import com.example.earthquake_codeit.Service.EarthquakeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

import static com.example.earthquake_codeit.Service.Specification.FieldFilterSpecification.*;
@Service
public class EarthquakeServiceImpl implements EarthquakeService {
    private final EarthquakeRepository earthquakeRepository;
    private final RestTemplate restTemplate;

    public EarthquakeServiceImpl(EarthquakeRepository earthquakeRepository, RestTemplate restTemplate) {
        this.earthquakeRepository = earthquakeRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public List<Earthquake> findAll() {
        return this.earthquakeRepository.findAll();
    }

    @Override
    public Page<Earthquake> findPage(float minMagnitude, Long afterTime, Integer pageNum, Integer pageSize) {
        Specification<Earthquake> specification = Specification
                .where(greaterThan(Earthquake.class, "mag", minMagnitude));
        if (afterTime != null) {
            specification = specification.and(greaterThan(Earthquake.class, "time", afterTime));
        }

        return this.earthquakeRepository.findAll(
                specification,
                PageRequest.of(pageNum - 1, pageSize)
        );
    }

    @Override
    public void deleteById(String id) {
        this.earthquakeRepository.deleteById(id);
    }

    @Override
    public Optional<Earthquake> findById(String id) {
        return this.earthquakeRepository.findById(id);
    }

    @Override
    @Transactional
    public void refreshData() {
        String endpoint = "https://earthquake.usgs.gov/earthquakes/feed/v1.0/summary/all_hour.geojson";
        EarthquakeCollection earthquakeCollection;
        try {
            earthquakeCollection = restTemplate.getForObject(endpoint, EarthquakeCollection.class);
        } catch (Exception e) {
            throw new ApiUnavailableException();
        }
        if (earthquakeCollection == null || earthquakeCollection.getFeatures() == null) {
            throw new InvalidApiResponseException();
        }
        this.earthquakeRepository.deleteAll();
        for (EarthquakeDto dto : earthquakeCollection.getFeatures()) {
            if (dto.getId() == null || dto.getProperties() == null) {
                continue;
            }

            Earthquake e = new Earthquake();

            e.setId(dto.getId());

            e.setMag(dto.getProperties().getMag());
            e.setPlace(dto.getProperties().getPlace());
            e.setMagType(dto.getProperties().getMagType());
            e.setTime(dto.getProperties().getTime());
            e.setTitle(dto.getProperties().getTitle());
            if(dto.getGeometry()!=null&&dto.getGeometry().getCoordinates().size()==3){
                e.setLongitude(dto.getGeometry().getCoordinates().get(0));
                e.setLatitude(dto.getGeometry().getCoordinates().get(1));
                e.setDepth(dto.getGeometry().getCoordinates().get(2));
            }
            try {
                this.earthquakeRepository.save(e);
            } catch (Exception ex) {
                throw new DatabaseException("Failed to save earthquake with id: " + dto.getId());
            }
        }


    }
}
