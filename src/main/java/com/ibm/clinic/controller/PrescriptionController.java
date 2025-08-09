package com.ibm.clinic.controller;

import com.ibm.clinic.dto.PrescriptionRequest;
import com.ibm.clinic.model.Appointment;
import com.ibm.clinic.model.Prescription;
import com.ibm.clinic.repository.AppointmentRepository;
import com.ibm.clinic.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    /**
     * Endpoint para guardar una nueva receta.
     * La validación del token es manejada por Spring Security.
     * @param request El cuerpo de la solicitud con los datos de la receta.
     * @return Un mensaje de éxito o error.
     */
    @PostMapping
    public ResponseEntity<?> createPrescription(@RequestBody PrescriptionRequest request) {
        try {
            Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                    .orElseThrow(() -> new RuntimeException("Appointment not found"));

            Prescription prescription = new Prescription();
            prescription.setAppointment(appointment);
            prescription.setMedicationName(request.getMedicationName());
            prescription.setDosage(request.getDosage());
            prescription.setInstructions(request.getInstructions());
            prescription.setIssuedDate(LocalDate.now());

            prescriptionRepository.save(prescription);

            return ResponseEntity.ok().body("{\"message\": \"Prescription created successfully\"}");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}
