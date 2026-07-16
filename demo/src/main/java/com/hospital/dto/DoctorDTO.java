package com.hospital.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorDTO {

    private Long id;
    private Long userId;
    private String doctorName;
    private Long departmentId;
    private String departmentName;
    private String specialization;
    private Integer experience;
    private Double consultationFee;
}