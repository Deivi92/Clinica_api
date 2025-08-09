document.addEventListener('DOMContentLoaded', () => {
    const API_URL = 'http://127.0.0.1:8080/api';

    const patientLoginForm = document.getElementById('patient-login-form');
    const doctorLoginForm = document.getElementById('doctor-login-form');
    const adminLoginForm = document.getElementById('admin-login-form');
    const addDoctorForm = document.getElementById('add-doctor-form');
    const searchDoctorForm = document.getElementById('search-doctor-form');
    const appointmentList = document.getElementById('appointment-list');
    const errorMessage = document.getElementById('error-message');
    const successMessage = document.getElementById('success-message');

    // Helper para mostrar mensajes
    const showMessage = (element, message, isError = true) => {
        if (element) {
            element.textContent = message;
            element.style.display = 'block';
            element.className = isError ? 'error-message' : 'success-message';
        }
    };

    // Función de Login Genérica
    const handleLogin = async (email, password, role) => {
        try {
            const response = await fetch(`${API_URL}/auth/login`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ email, password })
            });

            if (!response.ok) {
                throw new Error('Credenciales incorrectas o error del servidor.');
            }

            const data = await response.json();
            localStorage.setItem('jwt', data.jwt);
            localStorage.setItem('userEmail', email); // Guardamos el email para futuras referencias

            // Redirigir según el rol
            if (role === 'patient') window.location.href = 'patient.html';
            if (role === 'doctor') window.location.href = 'doctor.html';
            if (role === 'admin') window.location.href = 'admin.html';

        } catch (error) {
            showMessage(errorMessage, error.message);
        }
    };

    // --- Lógica de la Página de Login (index.html) ---
    if (patientLoginForm) {
        patientLoginForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const email = document.getElementById('patient-email').value;
            const password = document.getElementById('patient-password').value;
            handleLogin(email, password, 'patient');
        });
    }
    if (doctorLoginForm) {
        doctorLoginForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const email = document.getElementById('doctor-email').value;
            const password = document.getElementById('doctor-password').value;
            handleLogin(email, password, 'doctor');
        });
    }
    if (adminLoginForm) {
        adminLoginForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const email = document.getElementById('admin-email').value;
            const password = document.getElementById('admin-password').value;
            handleLogin(email, password, 'admin');
        });
    }

    // --- Lógica del Panel de Admin (admin.html) ---
    if (addDoctorForm) {
        addDoctorForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const token = localStorage.getItem('jwt');
            const doctorData = {
                name: document.getElementById('doctor-name').value,
                specialty: document.getElementById('doctor-specialty').value,
                email: document.getElementById('doctor-email').value,
                password: document.getElementById('doctor-password').value,
                phoneNumber: document.getElementById('doctor-phone').value
            };

            try {
                const response = await fetch(`${API_URL}/doctors`, {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        'Authorization': `Bearer ${token}`
                    },
                    body: JSON.stringify(doctorData)
                });
                if (!response.ok) throw new Error('No se pudo agregar el doctor.');
                showMessage(successMessage, 'Doctor agregado con éxito.', false);
                addDoctorForm.reset();
            } catch (error) {
                showMessage(errorMessage, error.message);
            }
        });
    }

    // --- Lógica del Panel de Paciente (patient.html) ---
    if (searchDoctorForm) {
        searchDoctorForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const specialty = document.getElementById('specialty-search').value;
            const resultsContainer = document.getElementById('doctor-results');
            resultsContainer.innerHTML = ''; // Limpiar resultados anteriores

            try {
                const response = await fetch(`${API_URL}/doctors/specialty/${specialty}`);
                if (!response.ok) throw new Error('Error al buscar doctores.');
                const doctors = await response.json();
                
                if (doctors.length === 0) {
                    resultsContainer.innerHTML = '<p>No se encontraron doctores con esa especialidad.</p>';
                } else {
                    doctors.forEach(doc => {
                        const docElement = document.createElement('div');
                        docElement.className = 'result-item';
                        docElement.innerHTML = `<strong>${doc.name}</strong><br>Especialidad: ${doc.specialty}<br>Email: ${doc.email}`;
                        resultsContainer.appendChild(docElement);
                    });
                }
            } catch (error) {
                resultsContainer.innerHTML = `<p class="error-message">${error.message}</p>`;
            }
        });
    }

    // --- Lógica del Panel de Doctor (doctor.html) ---
    if (appointmentList) {
        // Para obtener el ID del doctor, primero necesitamos buscarlo por su email guardado
        const findDoctorByEmail = async (email) => {
            const token = localStorage.getItem('jwt');
            const response = await fetch(`${API_URL}/doctors`, { // Usamos el endpoint que lista todos los doctores
                headers: { 'Authorization': `Bearer ${token}` }
            });
            if (!response.ok) throw new Error('No se pudo obtener la lista de doctores.');
            const doctors = await response.json();
            const currentDoctor = doctors.find(doc => doc.email === email);
            return currentDoctor ? currentDoctor.doctorId : null;
        };

        const loadAppointments = async () => {
            const userEmail = localStorage.getItem('userEmail');
            const token = localStorage.getItem('jwt');
            if (!userEmail || !token) {
                appointmentList.innerHTML = '<p class="error-message">No estás autenticado.</p>';
                return;
            }

            try {
                const doctorId = await findDoctorByEmail(userEmail);
                if (!doctorId) throw new Error('No se pudo encontrar el perfil del doctor.');

                const response = await fetch(`${API_URL}/appointments/doctor/${doctorId}`, {
                    headers: { 'Authorization': `Bearer ${token}` }
                });
                if (!response.ok) throw new Error('No se pudieron cargar las citas.');
                const appointments = await response.json();

                if (appointments.length === 0) {
                    appointmentList.innerHTML = '<p>No tienes citas programadas.</p>';
                } else {
                    appointments.forEach(app => {
                        const appElement = document.createElement('div');
                        appElement.className = 'appointment-item';
                        appElement.innerHTML = `<strong>Paciente:</strong> ${app.patient.firstName} ${app.patient.lastName}<br>
                                            <strong>Fecha y Hora:</strong> ${new Date(app.appointmentTime).toLocaleString()}<br>
                                            <strong>Estado:</strong> ${app.status}`;
                        appointmentList.appendChild(appElement);
                    });
                }
            } catch (error) {
                appointmentList.innerHTML = `<p class="error-message">${error.message}</p>`;
            }
        };

        loadAppointments();
    }
});
