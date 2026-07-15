package com.aarjava.properties.controller;

import com.aarjava.properties.entity.Enquiry;
import com.aarjava.properties.repository.EnquiryRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enquiries")
@CrossOrigin(origins = "*")
public class EnquiryController {

    private final EnquiryRepository repository;

    public EnquiryController(EnquiryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Enquiry> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Enquiry create(@RequestBody Enquiry enquiry) {
        return repository.save(enquiry);
    }

    @PutMapping("/{id}/status")
    public Enquiry updateStatus(@PathVariable Long id, @RequestParam String status) {
        Enquiry e = repository.findById(id).orElseThrow();
        e.setStatus(status);
        return repository.save(e);
    }
}