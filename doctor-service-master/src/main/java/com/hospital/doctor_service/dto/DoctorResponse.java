package com.hospital.doctor_service.dto;

import com.hospital.doctor_service.enums.DoctorStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorResponse {

    private Long id;

    private String doctorCode;

    private String firstName;

    private String lastName;

    private String specialization;

    private String department;

    private String qualification;

    private Integer experience;

    private String email;

    private String mobile;

    private BigDecimal consultationFee;

    private DoctorStatus status;

    private LocalDateTime createdAt;

}
