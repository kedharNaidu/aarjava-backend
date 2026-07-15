package com.aarjava.properties.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aarjava.properties.entity.Testimonial;

public interface TestimonialRepository extends JpaRepository<Testimonial, Long> {
}