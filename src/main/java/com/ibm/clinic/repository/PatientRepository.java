package com.ibm.clinic.repository;

import com.ibm.clinic.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

    /**
     * Encuentra un paciente por su email o por su número de teléfono.
     * Spring Data JPA genera la consulta automáticamente a partir del nombre del método.
     * @param email El email del paciente.
     * @param phoneNumber El número de teléfono del paciente.
     * @return Un Optional que contiene al paciente si se encuentra.
     */
    Optional<Patient> findByEmailOrPhoneNumber(String email, String phoneNumber);

    Optional<Patient> findByEmail(String email);

}
