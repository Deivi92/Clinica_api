package com.ibm.clinic.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AppointmentRequest {
    private Integer doctorId;
    private Integer patientId;
    private LocalDateTime appointmentTime;
}
