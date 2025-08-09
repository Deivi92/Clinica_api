package com.ibm.clinic.repository;

import com.ibm.clinic.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    List<Appointment> findByPatientPatientIdAndDoctorDoctorIdAndAppointmentTimeBetween(
        Integer patientId, 
        Integer doctorId, 
        LocalDateTime startOfDay, 
        LocalDateTime endOfDay
    );

    List<Appointment> findByDoctorDoctorIdAndAppointmentTimeBetween(
        Integer doctorId, 
        LocalDateTime startOfDay, 
        LocalDateTime endOfDay
    );
}
