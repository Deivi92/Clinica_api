# Proyecto: Sistema de Gestión de Clínica Inteligente (IBM)

Este archivo sirve como nuestro panel de control para seguir el progreso, almacenar los entregables y mantener el contexto del proyecto.

---

## Reglas del Proyecto y Contexto

*   **Objetivo:** Completar el laboratorio calificado de IBM generando todos los entregables requeridos.
*   **Enfoque:** Generar entregables de forma incremental a medida que se desarrolla la funcionalidad.
*   **Backend:** Java / Spring Boot
*   **Base de Datos:** MariaDB (local)
*   **Frontend:** HTML/CSS/JavaScript puro (Mínimo, para capturas de pantalla)
*   **DevOps:** Docker, GitHub Actions
*   **Calificación:** Se asume un sistema de calificación automatizado para código/salidas y manual para imágenes. La precisión es clave.

---

## Checklist de Entregables

| Pregunta | Puntos | Entregable Requerido | Estado | Resultado / URL / Ubicación |
| :--- | :--- | :--- | :--- | :--- |
| **Fase 1: Cimientos y Diseño** |
| Q1 | 9 | URL a `user-stories.md` | ✅ Completado | `user-stories.md` |
| Q2 | 5 | URL a `schema-design.md` | ✅ Completado | `schema-design.md` |
| **Fase 2: Backend y Base de Datos** |
| Q3 | 8 | URL a `Doctor.java` | ✅ Completado | `src/main/java/com/ibm/clinic/model/Doctor.java` |
| Q4 | 6 | URL a `Appointment.java` | ✅ Completado | `src/main/java/com/ibm/clinic/model/Appointment.java` |
| Q5 | 6 | URL a `DoctorController.java` | ✅ Completado | `src/main/java/com/ibm/clinic/controller/DoctorController.java` |
| Q6 | 6 | URL a `AppointmentService.java` | ✅ Completado | `src/main/java/com/ibm/clinic/service/AppointmentService.java` |
| Q7 | 6 | URL a `PrescriptionController.java` | ✅ Completado | `src/main/java/com/ibm/clinic/controller/PrescriptionController.java` |
| Q8 | 4 | URL a `PatientRepository.java` | ✅ Completado | `src/main/java/com/ibm/clinic/repository/PatientRepository.java` |
| Q9 | 5 | URL a `TokenService.java` | ✅ Completado | `src/main/java/com/ibm/clinic/service/TokenService.java` |
| Q10 | 5 | URL a `DoctorService.java` | ✅ Completado | `src/main/java/com/ibm/clinic/service/DoctorService.java` |
| Q19 | 5 | Salida de `SHOW TABLES;` | ✅ Completado | ```
Tables_in_clinicadb
appointments
doctors
patients
prescriptions
``` |
| Q20 | 5 | Salida de `SELECT` de 5 pacientes | ✅ Completado | ```
patient_id	first_name	last_name	email	phone_number	date_of_birth
1	Carlos	Ruiz	carlos.r@mail.com	123-456-7890	1990-01-15
2	Laura	Gomez	laura.g@mail.com	098-765-4321	1985-03-20
3	Pedro	Sanchez	pedro.s@mail.com	112-233-4455	1978-07-01
4	Sofia	Diaz	sofia.d@mail.com	667-788-9900	2000-11-10
5	Javier	Castro	javier.c@mail.com	223-344-5566	1995-05-25
``` |
| Q21 | 5 | Salida de `CALL GetDailyAppointmentReportByDoctor` | ✅ Completado | ```
appointment_id	doctor_name	first_name	last_name	appointment_time	status
1	Ana Garcia	Carlos	Ruiz	2025-08-08 10:00:00	SCHEDULED
``` |
| Q22 | 5 | Salida de `CALL GetDoctorWithMostPatientsByMonth` | ✅ Completado | ```
doctor_id	doctor_name	unique_patients_count
1	Ana Garcia	2
``` |
| Q23 | 5 | Salida de `CALL GetDoctorWithMostPatientsByYear` | ✅ Completado | ```
doctor_id	doctor_name	unique_patients_count
1	Ana Garcia	2
``` |
| **Fase 3: Integración y Pruebas Funcionales** |
| Q13 | 1 | Captura: Login Admin | ✅ Completado | Captura generada por el usuario |
| Q14 | 1 | Captura: Login Doctor | ✅ Completado | Captura generada por el usuario |
| Q15 | 1 | Captura: Login Paciente | ✅ Completado | Captura generada por el usuario |
| Q16 | 1 | Captura: Admin agrega Doctor | ✅ Completado | Captura generada por el usuario |
| Q17 | 1 | Captura: Paciente busca Doctor | ✅ Completado | Captura generada por el usuario |
| Q18 | 1 | Captura: Doctor ve citas | ✅ Completado | Captura generada por el usuario |
| Q24 | 5 | Salida `curl` GET todos los doctores | ✅ Completado | [{"doctorId":1,"name":"Ana Garcia","specialty":"Cardiologist","email":"ana.g@clinic.com","phoneNumber":"111-222-3333","password":"pass123","availableTimes":null},{"doctorId":2,"name":"Juan Perez","specialty":"Pediatrician","email":"juan.p@clinic.com","phoneNumber":"444-555-6666","password":"pass456","availableTimes":null},{"doctorId":3,"name":"Maria Lopez","specialty":"Dermatologist","email":"maria.l@clinic.com","phoneNumber":"777-888-9999","password":"pass789","availableTimes":null},{"doctorId":4,"name":"Dr. Juan Pérez","specialty":"Cardiología","email":"juan.perez@clinic.com","phoneNumber":"555-1234","password":"$2a$10$QCwXkGmx7dymakaC1hIaMeJMFxlLEeUtLv2C0e7SBfCA7oZlx9/Ce","availableTimes":"{}"},{"doctorId":5,"name":"Arturo ","specialty":"Cardiologia","email":"trianadeivgsgi92@gmail.com","phoneNumber":"3212528230 ","password":"$2a$10$TA7JJjC4z.PrCri4NywF5eujWGlHdL00gn6.7khzdkta.A15QWo.6","availableTimes":null}]
| Q25 | 5 | Salida `curl` GET citas de paciente | ✅ Completado | []
| Q26 | 5 | Salida `curl` GET doctores por especialidad | ✅ Completado | [{"doctorId":4,"name":"Dr. Juan Pérez","specialty":"Cardiología","email":"juan.perez@clinic.com","phoneNumber":"555-1234","password":"$2a$10$QCwXkGmx7dymakaC1hIaMeJMFxlLEeUtLv2C0e7SBfCA7oZlx9/Ce","availableTimes":"{}"},{"doctorId":5,"name":"Arturo ","specialty":"Cardiologia","email":"trianadeivgsgi92@gmail.com","phoneNumber":"3212528230 ","password":"$2a$10$TA7JJjC4z.PrCri4NywF5eujWGlHdL00gn6.7khzdkta.A15QWo.6","availableTimes":null}]
| **Fase 4: DevOps** |
| Q11 | 5 | URL a `Dockerfile` | ✅ Completado | `Dockerfile` |
| Q12 | 5 | URL a workflow de GitHub Actions | ✅ Completado | `.github/workflows/main.yml` |

---

## Historial de Depuración y Soluciones Recientes

### Problemas y Soluciones (09 de Agosto de 2025)

*   **Problema:** `PortInUseException` al iniciar la aplicación.
    *   **Causa:** Procesos Java "zombis" de ejecuciones anteriores no se cerraban correctamente.
    *   **Solución:** Ejecutar `pkill -f java` antes de cada nueva ejecución para asegurar que no haya procesos Java en el puerto 8080.

*   **Problema:** `BadCredentialsException` al intentar iniciar sesión con `carlos.r@mail.com`.
    *   **Causa:** La contraseña del paciente en la base de datos (`patients` tabla) no estaba correctamente hasheada con BCrypt, a pesar de intentos previos de actualización. La consulta directa a la DB reveló un hash incompleto.
    *   **Solución:** Actualizar manualmente la contraseña de `carlos.r@mail.com` en la tabla `patients` con el hash BCrypt completo y correcto: `$2a$10$Kqt6hR6TYlL7uvbejRU1/eJXWhOQ4TXGR3maI/3hVVpLFlqZ3rrVC`.

*   **Problema:** `io.jsonwebtoken.security.WeakKeyException` al generar el token JWT.
    *   **Causa:** La clave secreta (`jwt.secret`) configurada en `application.properties` era demasiado corta (472 bits) para el algoritmo HS512, que requiere un mínimo de 512 bits.
    *   **Solución:** Actualizar la clave `jwt.secret` en `application.properties` a una cadena más larga (ej: `aVeryVeryLongAndSecureSecretKeyThatIsAtLeast512BitsLongForHS512Algorithm`) para cumplir con el requisito de longitud.

*   **Problema:** `403 Forbidden` al acceder al frontend.
    *   **Causa:** La configuración de seguridad de Spring (`SecurityConfig.java`) no permitía el acceso público a los archivos estáticos (`.html`, `.css`, `.js`).
    *   **Solución:** Añadir una regla `permitAll()` para los archivos del frontend.

*   **Problema:** `BadCredentialsException` para el doctor después de actualizar la contraseña.
    *   **Causa:** La inserción de la contraseña encriptada desde la línea de comandos estaba siendo corrompida por la shell.
    *   **Solución:** Escribir el comando `UPDATE` en un archivo `.sql` temporal y ejecutarlo usando redirección de entrada (`<`) para evitar la interpretación de la shell.

---

## Flujo de Trabajo de Depuración Efectivo

Durante este proyecto, establecimos un flujo de trabajo muy efectivo para desarrollar, probar y depurar la aplicación de Spring Boot, conocido como un **"Ciclo de Desarrollo y Depuración del Lado del Servidor"**.

Los pasos son los siguientes:

1.  **Compilar y Empaquetar (`mvn clean install`):** Después de cualquier cambio en el código (backend o frontend), se ejecuta este comando para asegurar que la aplicación esté actualizada y empaquetada en un archivo `.jar` ejecutable.
2.  **Ejecutar con Logs (`java -jar ... > application.log 2>&1 &`):** Se inicia la aplicación en segundo plano, redirigiendo toda la salida (estándar y de error) a un archivo `application.log`. Es crucial activar el nivel `DEBUG` en `application.properties` para obtener la máxima información.
3.  **Probar Funcionalidad (UI o `curl`):** Se interactúa con la aplicación, ya sea a través de la interfaz de usuario en un navegador o enviando peticiones directas a la API con herramientas como `curl`.
4.  **Revisar Logs (`tail -f application.log` o `cat application.log`):** Inmediatamente después de probar, se revisa el archivo `application.log` para ver en tiempo real los registros generados por el servidor. Este paso es la clave para entender el comportamiento interno de la aplicación, diagnosticar errores de lógica, excepciones o problemas de configuración que no son visibles desde el exterior.

Este ciclo permite una retroalimentación muy rápida y es fundamental para resolver problemas complejos de manera eficiente.
