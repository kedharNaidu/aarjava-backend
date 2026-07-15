package com.aarjava.properties.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "enquiries")
@Data
public class Enquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private String email;

    @Column(length = 1000)
    private String message;

    private Long propertyId;       // which property they enquired about (nullable = general enquiry)
    private LocalDateTime submittedAt = LocalDateTime.now();
    private String status = "NEW"; // NEW, CONTACTED, CLOSED
}