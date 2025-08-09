package com.ibm.clinic.dto;

import lombok.Data;

@Data
public class PrescriptionRequest {
    private Integer appointmentId;
    private String medicationName;
    private String dosage;
    private String instructions;
}
