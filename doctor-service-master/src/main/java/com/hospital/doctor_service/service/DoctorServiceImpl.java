package com.hospital.doctor_service.service;

import com.hospital.doctor_service.dto.DoctorRequest;
import com.hospital.doctor_service.dto.DoctorResponse;
import com.hospital.doctor_service.entity.Doctor;
import com.hospital.doctor_service.enums.DoctorStatus;
import com.hospital.doctor_service.repository.DoctorRepository;
import com.hospital.doctor_service.exception.DoctorNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    @Override
    public DoctorResponse registerDoctor(DoctorRequest request) {

        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (doctorRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile number already exists");
        }

        Doctor doctor = Doctor.builder()
                .doctorCode(generateDoctorCode())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .specialization(request.getSpecialization())
                .department(request.getDepartment())
                .qualification(request.getQualification())
                .experience(request.getExperience())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .consultationFee(request.getConsultationFee())
                .status(DoctorStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();

        Doctor savedDoctor = doctorRepository.save(doctor);

        return mapToResponse(savedDoctor);
    }

    @Override
    public DoctorResponse getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new DoctorNotFoundException("Doctor not found with id : " + id));

        return mapToResponse(doctor);
    }

    @Override
    public List<DoctorResponse> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public DoctorResponse updateDoctor(Long id,
                                       DoctorRequest request) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new DoctorNotFoundException("Doctor not found with id : " + id));

        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setDepartment(request.getDepartment());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperience(request.getExperience());
        doctor.setEmail(request.getEmail());
        doctor.setMobile(request.getMobile());
        doctor.setConsultationFee(request.getConsultationFee());

        Doctor updatedDoctor = doctorRepository.save(doctor);

        return mapToResponse(updatedDoctor);
    }

    @Override
    public void deleteDoctor(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() ->
                        new DoctorNotFoundException("Doctor not found with id : " + id));

        doctorRepository.delete(doctor);
    }

    @Override
    public List<DoctorResponse> getDoctorsByDepartment(String department) {

        return doctorRepository.findByDepartment(department)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<DoctorResponse> getDoctorsBySpecialization(String specialization) {

        return doctorRepository.findBySpecialization(specialization)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Converts Entity to DTO
     */
    private DoctorResponse mapToResponse(Doctor doctor) {

        return DoctorResponse.builder()
                .id(doctor.getId())
                .doctorCode(doctor.getDoctorCode())
                .firstName(doctor.getFirstName())
                .lastName(doctor.getLastName())
                .specialization(doctor.getSpecialization())
                .department(doctor.getDepartment())
                .qualification(doctor.getQualification())
                .experience(doctor.getExperience())
                .email(doctor.getEmail())
                .mobile(doctor.getMobile())
                .consultationFee(doctor.getConsultationFee())
                .status(doctor.getStatus())
                .createdAt(doctor.getCreatedAt())
                .build();
    }

    /**
     * Generates Unique Doctor Code
     * Example : DOC-A1B2C3D4
     */
    private String generateDoctorCode() {

        return "DOC-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();
    }

}