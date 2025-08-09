DELIMITER //
CREATE PROCEDURE GetDailyAppointmentReportByDoctor(IN doc_id INT, IN appt_date DATE)
BEGIN
    SELECT
        a.appointment_id,
        d.name AS doctor_name,
        p.first_name,
        p.last_name,
        a.appointment_time,
        a.status
    FROM
        appointments a
    JOIN
        doctors d ON a.doctor_id = d.doctor_id
    JOIN
        patients p ON a.patient_id = p.patient_id
    WHERE
        a.doctor_id = doc_id AND DATE(a.appointment_time) = appt_date;
END //
DELIMITER ;
