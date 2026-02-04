import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8080/api/auth", // ton backend
  headers: {
    "Content-Type": "application/json"
  },
  withCredentials: true // si tu utilises les cookies
});

// Ajouter un interceptor pour inclure le JWT automatiquement
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token"); // récupérer le JWT
    if (token) {
      config.headers.Authorization = `Bearer ${token}`; // l'ajouter au header
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

export default api;
