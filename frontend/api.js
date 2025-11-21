const API_BASE_URL = 'http://localhost:8080/api';

// Authentication API
export const authAPI = {
    register: (data) => fetch(`${API_BASE_URL}/auth/register`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    }),
    
    login: (data) => fetch(`${API_BASE_URL}/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    })
};

// Services API
export const servicesAPI = {
    getAll: () => fetch(`${API_BASE_URL}/services`),
    
    getById: (id) => fetch(`${API_BASE_URL}/services/${id}`, {
        headers: { 'Authorization': `Bearer ${getToken()}` }
    })
};

// Time Slots API
export const timeSlotsAPI = {
    getAvailable: (providerId, from, to) => 
        fetch(`${API_BASE_URL}/timeslots/provider/${providerId}/available?from=${from}&to=${to}`)
};

// Appointments API
export const appointmentsAPI = {
    create: (data) => fetch(`${API_BASE_URL}/appointments`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${getToken()}`
        },
        body: JSON.stringify(data)
    }),
    
    getByCustomer: (customerId) => fetch(`${API_BASE_URL}/appointments/customer/${customerId}`, {
        headers: { 'Authorization': `Bearer ${getToken()}` }
    }),
    
    cancel: (appointmentId, userId) => fetch(`${API_BASE_URL}/appointments/${appointmentId}/cancel?userId=${userId}`, {
        method: 'PUT',
        headers: { 'Authorization': `Bearer ${getToken()}` }
    })
};

// Helper functions
function getToken() {
    return localStorage.getItem('token');
}

export function setToken(token) {
    localStorage.setItem('token', token);
}

export function clearAuth() {
    localStorage.clear();
}
