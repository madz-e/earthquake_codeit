package com.example.earthquake_codeit.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Earthquake {

    @Id
    private String id;

    //properties
    private Float mag;
    private String magType;
    private String place;
    private String title;
    private Long time;

    //geometry
    private Double longitude;
    private Double latitude;
    private Double depth;




}
