package com.hospital.doctor_service.service;

import com.hospital.doctor_service.dto.DoctorRequest;
import com.hospital.doctor_service.dto.DoctorResponse;

import java.util.List;

public interface DoctorService {

    DoctorResponse registerDoctor(DoctorRequest request);

    DoctorResponse getDoctorById(Long id);

    List<DoctorResponse> getAllDoctors();

    DoctorResponse updateDoctor(Long id, DoctorRequest request);

    void deleteDoctor(Long id);

    List<DoctorResponse> getDoctorsByDepartment(String department);

    List<DoctorResponse> getDoctorsBySpecialization(String specialization);

}
