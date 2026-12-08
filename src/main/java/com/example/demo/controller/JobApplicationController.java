package com.example.demo.controller;

import com.example.demo.model.JobApplication;
import com.example.demo.service.JobApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/jobapplications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    // GET all
    @GetMapping
    public List<JobApplication> getAll() {
        return service.getAllApplications();
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<JobApplication> getById(@PathVariable int id) {
        JobApplication a = service.getApplicationById(id);
        if (a == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(a);
    }

    // POST: create
    @PostMapping
    public ResponseEntity<String> create(@RequestBody JobApplication a) {
        service.addApplication(a);
        return ResponseEntity.status(HttpStatus.CREATED).body("Job application created");
    }

    // PUT: update
    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable int id, @RequestBody JobApplication a) {
        if (!service.updateApplication(id, a)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application with id " + id + " not found");
        }
        return ResponseEntity.ok("Job application with id " + id + " updated");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        if (!service.deleteApplication(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application with id " + id + " not found");
        }
        return ResponseEntity.ok("Job application with id " + id + " deleted");
    }

    // GET /api/jobapplications/sorted — заявки, отсортированные по зарплате
    @GetMapping("/sorted")
    public List<JobApplication> getSorted() {
        return service.getSortedBySalary();
    }
}