package com.hospital.doctor_service.repository;

import com.hospital.doctor_service.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    Optional<Doctor> findByDoctorCode(String doctorCode);

    Optional<Doctor> findByEmail(String email);

    Optional<Doctor> findByMobile(String mobile);

    List<Doctor> findByDepartment(String department);

    List<Doctor> findBySpecialization(String specialization);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

}