package com.aarjava.properties.repository;

import com.aarjava.properties.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property, Long> {
}