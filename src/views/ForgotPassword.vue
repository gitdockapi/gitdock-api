<template>
  <div class="min-h-screen flex flex-col items-center justify-center bg-gray-50">
    <div class="w-96 bg-white p-8 rounded-xl shadow-lg text-center">
      <h1 class="text-2xl font-bold mb-4">Mot de passe oublié</h1>
      <p class="text-gray-500 mb-6">
        Entrez votre email pour recevoir un lien de réinitialisation
      </p>

      <input
        v-model="email"
        type="email"
        placeholder="name@company.com"
        class="mb-4 w-full border px-3 py-2 rounded focus:outline-none focus:ring-2 focus:ring-indigo-400"
      />

      <button
        @click="submitForgotPassword"
        class="w-full py-2 bg-indigo-900 text-white rounded font-semibold hover:bg-indigo-800 transition"
      >
        Envoyer le lien
      </button>

      <p v-if="message" :class="{'text-green-600': success, 'text-red-500': !success}" class="mt-4">
        {{ message }}
      </p>
    </div>
  </div>
</template>

<script setup>
import { ref } from "vue";
import api from "../services/api"; // Assure-toi que api.js est configuré

const email = ref("");
const message = ref("");
const success = ref(false);

const submitForgotPassword = async () => {
  if (!email.value) {
    message.value = "Veuillez saisir un email";
    success.value = false;
    return;
  }

  try {
    // Envoi dans le body JSON
    const response = await api.post("/forgot-password", { email: email.value });
    message.value = response.data;
    success.value = true;
  } catch (err) {
    message.value = err.response?.data || err.message;
    success.value = false;
  }
};
</script>
