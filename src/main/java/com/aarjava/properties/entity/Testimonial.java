package com.aarjava.properties.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "testimonials")
@Data
public class Testimonial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String city;
    private Integer rating;        // 1 to 5

    @Column(length = 1000)
    private String review;

    private LocalDate reviewDate = LocalDate.now();
    private Boolean approved = false;   // admin must approve before it shows publicly
}