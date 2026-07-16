package com.hospital.controller;

import com.hospital.entity.Patient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patient;
    }
}