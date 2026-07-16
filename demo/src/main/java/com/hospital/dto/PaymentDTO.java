package com.hospital.dto;

import com.hospital.entity.PaymentStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDTO {

    private Long id;
    private Long appointmentId;
    private Double amount;
    private PaymentStatus status;
    private LocalDateTime paymentDate;
}