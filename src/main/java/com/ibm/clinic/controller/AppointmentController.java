package com.ibm.clinic.controller;

import com.ibm.clinic.dto.AppointmentRequest;
import com.ibm.clinic.model.Appointment;
import com.ibm.clinic.model.Doctor;
import com.ibm.clinic.model.Patient;
import com.ibm.clinic.repository.DoctorRepository;
import com.ibm.clinic.repository.PatientRepository;
import com.ibm.clinic.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    /**
     * Endpoint para reservar una nueva cita.
     * @param request El cuerpo de la solicitud con los detalles de la cita.
     * @return La cita creada.
     */
    @PostMapping
    public ResponseEntity<?> bookAppointment(@RequestBody AppointmentRequest request) {
        try {
            Doctor doctor = doctorRepository.findById(request.getDoctorId())
                    .orElseThrow(() -> new RuntimeException("Doctor not found"));
            Patient patient = patientRepository.findById(request.getPatientId())
                    .orElseThrow(() -> new RuntimeException("Patient not found"));

            Appointment appointment = new Appointment();
            appointment.setDoctor(doctor);
            appointment.setPatient(patient);
            appointment.setAppointmentTime(request.getAppointmentTime());
            appointment.setStatus(Appointment.AppointmentStatus.SCHEDULED);

            Appointment savedAppointment = appointmentService.bookAppointment(appointment);
            return ResponseEntity.ok(savedAppointment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    /**
     * Endpoint para obtener las citas de un paciente.
     * (Simplificado para la demo, podría requerir el ID del paciente del token).
     * @param patientId El ID del paciente.
     * @return Una lista de citas.
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> getPatientAppointments(@PathVariable Integer patientId) {
        // En una app real, se buscarían las citas del paciente autenticado.
        // Esta es una implementación simplificada.
        // List<Appointment> appointments = appointmentRepository.findByPatientId(patientId);
        // return ResponseEntity.ok(appointments);
        return ResponseEntity.ok(List.of()); // Placeholder
    }

    /**
     * Endpoint para obtener las citas de un doctor.
     * @param doctorId El ID del doctor.
     * @return Una lista de citas.
     */
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Appointment>> getDoctorAppointments(@PathVariable Integer doctorId) {
        // Usamos el servicio para obtener las citas en una fecha específica (ej. hoy)
        // Para la demo, podríamos querer todas las citas futuras o pasadas.
        // Simplificando: obtenemos todas las citas para ese doctor sin filtro de fecha.
        List<Appointment> appointments = appointmentService.getAppointmentsForDoctorOnDate(doctorId, java.time.LocalDate.now());
        return ResponseEntity.ok(appointments);
    }
}
