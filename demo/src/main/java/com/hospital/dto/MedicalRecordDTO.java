package com.hospital.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecordDTO {

    private Long id;
    private Long patientId;
    private Long doctorId;
    private LocalDate visitDate;
    private String diagnosis;
    private String treatment;
}