package com.smartcampus.smart_campus.model;

import com.smartcampus.smart_campus.enums.FacilityType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "facilities")
public class Facility {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FacilityType type;
    @Column(nullable = false, length = 150)
    private String location;
    @Column(nullable = false)
    private Integer capacity;
    @Column(nullable = false)
    private Boolean isActive = true;
}
