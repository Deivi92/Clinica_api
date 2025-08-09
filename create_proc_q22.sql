DELIMITER //
CREATE PROCEDURE GetDoctorWithMostPatientsByMonth(IN target_month INT, IN target_year INT)
BEGIN
    SELECT
        d.doctor_id,
        d.name AS doctor_name,
        COUNT(DISTINCT a.patient_id) AS unique_patients_count
    FROM
        doctors d
    JOIN
        appointments a ON d.doctor_id = a.doctor_id
    WHERE
        MONTH(a.appointment_time) = target_month AND YEAR(a.appointment_time) = target_year
    GROUP BY
        d.doctor_id, d.name
    ORDER BY
        unique_patients_count DESC
    LIMIT 1;
END //
DELIMITER ;
