package com.hospital.doctor_service.controller;

import com.hospital.doctor_service.dto.DoctorRequest;
import com.hospital.doctor_service.dto.DoctorResponse;
import com.hospital.doctor_service.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public DoctorResponse registerDoctor(
            @Valid @RequestBody DoctorRequest request) {

        return doctorService.registerDoctor(request);
    }

    @GetMapping("/{id}")
    public DoctorResponse getDoctor(@PathVariable Long id) {

        return doctorService.getDoctorById(id);
    }

    @GetMapping
    public List<DoctorResponse> getAllDoctors() {

        return doctorService.getAllDoctors();
    }

    @PutMapping("/{id}")
    public DoctorResponse updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorRequest request) {

        return doctorService.updateDoctor(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) {

        doctorService.deleteDoctor(id);

        return "Doctor deleted successfully";
    }

    @GetMapping("/department/{department}")
    public List<DoctorResponse> getByDepartment(
            @PathVariable String department) {

        return doctorService.getDoctorsByDepartment(department);
    }

    @GetMapping("/specialization/{specialization}")
    public List<DoctorResponse> getBySpecialization(
            @PathVariable String specialization) {

        return doctorService.getDoctorsBySpecialization(specialization);
    }

}