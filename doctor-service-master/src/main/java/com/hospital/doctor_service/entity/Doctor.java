package com.hospital.doctor_service.entity;

import com.hospital.doctor_service.enums.DoctorStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="doctors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String doctorCode;

    private String firstName;

    private String lastName;

    private String specialization;

    private String department;

    private String qualification;

    private Integer experience;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String mobile;

    private BigDecimal consultationFee;

    @Enumerated(EnumType.STRING)
    private DoctorStatus status;

    private LocalDateTime createdAt;

}
