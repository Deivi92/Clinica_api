package com.ibm.clinic.service;

import com.ibm.clinic.model.Doctor;
import com.ibm.clinic.model.Patient;
import com.ibm.clinic.repository.DoctorRepository;
import com.ibm.clinic.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Intentar encontrar un paciente con el email
        Optional<Patient> patientOpt = patientRepository.findByEmail(email);
        if (patientOpt.isPresent()) {
            Patient patient = patientOpt.get();
            return new User(patient.getEmail(), patient.getPassword(), 
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_PATIENT")));
        }

        // Si no es un paciente, intentar encontrar un doctor
        Optional<Doctor> doctorOpt = doctorRepository.findByEmail(email);
        if (doctorOpt.isPresent()) {
            Doctor doctor = doctorOpt.get();
            return new User(doctor.getEmail(), doctor.getPassword(), 
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_DOCTOR")));
        }

        // Si no se encuentra en ninguna tabla, lanzar excepción
        throw new UsernameNotFoundException("User not found with email: " + email);
    }
}
