
package com.aarjava.properties.controller;

import com.aarjava.properties.entity.Testimonial;
import com.aarjava.properties.repository.TestimonialRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/testimonials")
@CrossOrigin(origins = "*")
public class TestimonialController {

    private final TestimonialRepository repository;

    public TestimonialController(TestimonialRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Testimonial> getApproved() {
        return repository.findAll().stream()
                .filter(Testimonial::getApproved)
                .toList();
    }

    @GetMapping("/all")
    public List<Testimonial> getAllForAdmin() {
        return repository.findAll();
    }

    @PostMapping
    public Testimonial create(@RequestBody Testimonial testimonial) {
        testimonial.setApproved(false);
        return repository.save(testimonial);
    }

    @PutMapping("/{id}/approve")
    public Testimonial approve(@PathVariable Long id) {
        Testimonial t = repository.findById(id).orElseThrow();
        t.setApproved(true);
        return repository.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}