package com.aarjava.properties.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "properties")
@Data
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;              // e.g. "Green Valley"
    private String propertyCode;       // e.g. "SL-101"

    @Enumerated(EnumType.STRING)
    private PropertyType type;         // OPEN_PLOT, APARTMENT, VILLA, COMMERCIAL

    @Enumerated(EnumType.STRING)
    private PropertyPurpose purpose;   // SALE, RENT, LEASE

    private String location;
    private Double price;
    private String areaValue;          // e.g. "200" 
    private String areaUnit;           // e.g. "Sq.Yd", "Sq.Ft"

    private Integer bedrooms;
    private Integer bathrooms;

    @Column(length = 3000)
    private String description;

    @Column(length = 1000)
    private String amenities;          // comma-separated for now

    @ElementCollection
    private List<String> imageUrls;

    @ElementCollection
    private List<String> videoUrls;

    private String brochureUrl;

    @Enumerated(EnumType.STRING)
    private PropertyStatus status;     // AVAILABLE, SOLD, RENTED

    private Boolean published = true;

    private String projectName;   // optional — e.g. "Aarjava Green City". Leave blank if this property isn't part of a project.

    @Enumerated(EnumType.STRING)
    private ProjectStatus projectStatus;  // optional — only used if projectName is set

    public enum PropertyType { OPEN_PLOT, APARTMENT, VILLA, COMMERCIAL }
    public enum PropertyPurpose { SALE, RENT, LEASE }
    public enum PropertyStatus { AVAILABLE, SOLD, RENTED }
    public enum ProjectStatus { ONGOING, COMPLETED, UPCOMING }
}