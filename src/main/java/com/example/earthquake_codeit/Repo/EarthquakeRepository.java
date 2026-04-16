package com.example.earthquake_codeit.Repo;

import com.example.earthquake_codeit.Model.Earthquake;
import org.springframework.stereotype.Repository;

@Repository
public interface EarthquakeRepository extends JpaSpecificationRepository<Earthquake,String> {
}
