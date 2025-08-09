# Diseño del Esquema de la Base de Datos (MySQL)

Este documento define el esquema de la base de datos para el Sistema de Gestión de Clínica Inteligente. Se utilizan cuatro tablas principales para gestionar la información de doctores, pacientes, citas y recetas.

---

### Diagrama de Relaciones (Conceptual)

```
+------------+       +---------------+       +-------------+
|  patients  |       | appointments  |       |   doctors   |
+------------+       +---------------+       +-------------+
| patient_id (PK) |----<| patient_id (FK) |       | doctor_id (PK) |
| email      |       | appointment_id(PK)|------>| name        |
| ...        |       | doctor_id (FK)  |       | specialty   |
+------------+       | appointment_time|       | ...         |
                 | ...             |       +-------------+
                 +---------------+       
                         |
                         |
                         v
                 +----------------+
                 |  prescriptions |
                 +----------------+
                 | prescription_id(PK)|
                 | appointment_id(FK)|
                 | ...              |
                 +----------------+
```

---

### Definición de Tablas

#### 1. Tabla `doctors`

Almacena la información sobre los doctores registrados en la clínica.

```sql
CREATE TABLE doctors (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    specialty VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone_number VARCHAR(20),
    password VARCHAR(255) NOT NULL, -- Se almacenará un hash
    available_times JSON, -- Ejemplo: {'monday': ['09:00-12:00', '14:00-17:00']}
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### 2. Tabla `patients`

Almacena la información de los pacientes que se registran en el sistema.

```sql
CREATE TABLE patients (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone_number VARCHAR(20) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL, -- Se almacenará un hash
    date_of_birth DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### 3. Tabla `appointments`

Tabla central que relaciona a doctores y pacientes para una cita.

-   `doctor_id`: Clave foránea que referencia a `doctors(doctor_id)`.
-   `patient_id`: Clave foránea que referencia a `patients(patient_id)`.

```sql
CREATE TABLE appointments (
    appointment_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_id INT NOT NULL,
    patient_id INT NOT NULL,
    appointment_time DATETIME NOT NULL,
    status ENUM('SCHEDULED', 'COMPLETED', 'CANCELLED') NOT NULL DEFAULT 'SCHEDULED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id)
);
```

#### 4. Tabla `prescriptions`

Almacena las recetas emitidas por un doctor durante una cita.

-   `appointment_id`: Clave foránea que referencia a `appointments(appointment_id)`.

```sql
CREATE TABLE prescriptions (
    prescription_id INT AUTO_INCREMENT PRIMARY KEY,
    appointment_id INT NOT NULL,
    medication_name VARCHAR(255) NOT NULL,
    dosage VARCHAR(100) NOT NULL,
    instructions TEXT,
    issued_date DATE NOT NULL,
    FOREIGN KEY (appointment_id) REFERENCES appointments(appointment_id)
);
```
