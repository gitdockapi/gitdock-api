<template>
    <div class="min-h-screen flex flex-col items-center justify-center bg-gray-100">
      <h1 class="text-3xl font-bold text-indigo-900">Bienvenue sur votre Dashboard</h1>
      <p class="mt-4 text-gray-600">Vous êtes connecté !</p>
    </div>
  </template>
  
  <script setup>
import { onMounted } from 'vue';
import api from '../services/api';

onMounted(async () => {
  const token = localStorage.getItem("token");
  if (!token) {
    // Pas de token → rediriger vers login
    window.location.href = '/login';
    return;
  }

  // Optionnel : vérifier côté backend si le token est valide
  try {
    await api.get('/dashboard-data', {
      headers: { Authorization: `Bearer ${token}` }
    });
  } catch (err) {
    // Token invalide → rediriger vers login
    localStorage.removeItem("token");
    window.location.href = '/login';
  }
});
</script>

  