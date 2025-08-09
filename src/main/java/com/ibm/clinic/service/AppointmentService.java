package com.ibm.clinic.service;

import com.ibm.clinic.model.Appointment;
import com.ibm.clinic.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    /**
     * Reserva una nueva cita.
     * @param appointment La cita a guardar.
     * @return La cita guardada.
     */
    public Appointment bookAppointment(Appointment appointment) {
        // Aquí se podría añadir lógica de validación (ej. verificar disponibilidad)
        return appointmentRepository.save(appointment);
    }

    /**
     * Recupera las citas de un paciente con un doctor en una fecha específica.
     * @param patientId El ID del paciente.
     * @param doctorId El ID del doctor.
     * @param date La fecha de las citas.
     * @return Una lista de citas que coinciden con los criterios.
     */
    public List<Appointment> getAppointmentsForPatientAndDoctorOnDate(Integer patientId, Integer doctorId, LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
                return appointmentRepository.findByPatientPatientIdAndDoctorDoctorIdAndAppointmentTimeBetween(patientId, doctorId, startOfDay, endOfDay);
    }

    /**
     * Recupera todas las citas de un doctor para una fecha específica.
     * @param doctorId El ID del doctor.
     * @param date La fecha de las citas.
     * @return Una lista de citas.
     */
    public List<Appointment> getAppointmentsForDoctorOnDate(Integer doctorId, LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        return appointmentRepository.findByDoctorDoctorIdAndAppointmentTimeBetween(doctorId, startOfDay, endOfDay);
    }
}
