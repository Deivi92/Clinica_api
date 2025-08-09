package com.ibm.clinic.controller;

import com.ibm.clinic.model.Doctor;
import com.ibm.clinic.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    /**
     * Endpoint para obtener la disponibilidad de un doctor en una fecha específica.
     * La validación del token es manejada por Spring Security.
     * @param doctorId El ID del doctor.
     * @param date La fecha para consultar la disponibilidad.
     * @return Una lista de horarios disponibles.
     */
    @GetMapping("/{doctorId}/availability")
    public ResponseEntity<List<String>> getDoctorAvailability(
            @PathVariable Integer doctorId, 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        
        List<String> availableTimes = doctorService.getAvailableTimes(doctorId, date);
        return ResponseEntity.ok(availableTimes);
    }

    /**
     * Endpoint para obtener todos los doctores.
     * @return Una lista de todos los doctores.
     */
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = doctorService.findAll();
        return ResponseEntity.ok(doctors);
    }

    /**
     * Endpoint para obtener doctores por especialidad.
     * @param specialty La especialidad a buscar.
     * @return Una lista de doctores con la especialidad especificada.
     */
    @GetMapping("/specialty/{specialty}")
    public ResponseEntity<List<Doctor>> getDoctorsBySpecialty(@PathVariable String specialty) {
        List<Doctor> doctors = doctorService.findBySpecialty(specialty);
        return ResponseEntity.ok(doctors);
    }

    /**
     * Endpoint para que un administrador agregue un nuevo doctor.
     * (La autorización a nivel de rol se podría añadir aquí).
     * @param doctor El doctor a agregar.
     * @return El doctor guardado.
     */
    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
        Doctor savedDoctor = doctorService.save(doctor);
        return ResponseEntity.ok(savedDoctor);
    }
}
