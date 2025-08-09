package com.ibm.clinic.service;

import com.ibm.clinic.model.Doctor;
import com.ibm.clinic.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Valida las credenciales de un doctor y devuelve el doctor si son correctas.
     * @param email El email del doctor.
     * @param password La contraseña del doctor.
     * @return Un Optional que contiene al doctor si la autenticación es exitosa.
     */
    public Optional<Doctor> login(String email, String password) {
        Optional<Doctor> doctorOpt = doctorRepository.findByEmail(email);
        if (doctorOpt.isPresent() && passwordEncoder.matches(password, doctorOpt.get().getPassword())) {
            return doctorOpt;
        }
        return Optional.empty();
    }

    /**
     * Devuelve los horarios disponibles para un doctor en una fecha específica.
     * (Esta es una implementación simplificada. Una implementación real 
     * debería parsear el JSON de availableTimes y cruzarlo con las citas ya agendadas).
     * @param doctorId El ID del doctor.
     * @param date La fecha para la cual se quiere la disponibilidad.
     * @return Una lista de cadenas representando los horarios disponibles.
     */
    public List<String> getAvailableTimes(Integer doctorId, LocalDate date) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        if (doctorOpt.isPresent()) {
            // Lógica para parsear el JSON y determinar la disponibilidad real
            // Por ahora, devolvemos un valor de ejemplo
            return List.of("09:00-10:00", "11:00-12:00");
        }
        return Collections.emptyList();
    }

    public List<Doctor> findBySpecialty(String specialty) {
        return doctorRepository.findBySpecialty(specialty);
    }

    public Doctor save(Doctor doctor) {
        doctor.setPassword(passwordEncoder.encode(doctor.getPassword()));
        return doctorRepository.save(doctor);
    }

    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }
}
