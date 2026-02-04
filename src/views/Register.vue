<template>
    <div class="min-h-screen flex flex-col items-center bg-gray-50">
      <div class="mt-16 w-96 bg-white p-8 rounded-xl shadow-lg text-center">
        <h1 class="text-2xl font-bold mb-2">Create Account</h1>
        <p class="text-gray-500 mb-5">Sign up for GITDOCK</p>
  
        <form @submit.prevent="register">
          <!-- Username -->
          <div class="mb-4 text-left">
            <label class="text-gray-600 text-sm font-medium">Username</label>
            <input v-model="username" type="text" class="mt-1 w-full border px-3 py-2 rounded focus:outline-none focus:ring-2 focus:ring-indigo-400" required />
          </div>
  
          <!-- First Name -->
          <div class="mb-4 text-left">
            <label class="text-gray-600 text-sm font-medium">First Name</label>
            <input v-model="firstName" type="text" class="mt-1 w-full border px-3 py-2 rounded focus:outline-none focus:ring-2 focus:ring-indigo-400" />
          </div>
  
          <!-- Last Name -->
          <div class="mb-4 text-left">
            <label class="text-gray-600 text-sm font-medium">Last Name</label>
            <input v-model="lastName" type="text" class="mt-1 w-full border px-3 py-2 rounded focus:outline-none focus:ring-2 focus:ring-indigo-400" />
          </div>
  
          <!-- Email -->
          <div class="mb-4 text-left">
            <label class="text-gray-600 text-sm font-medium">Email</label>
            <input v-model="email" type="email" class="mt-1 w-full border px-3 py-2 rounded focus:outline-none focus:ring-2 focus:ring-indigo-400" required />
          </div>
  
          <!-- Password -->
          <div class="mb-4 text-left">
            <label class="text-gray-600 text-sm font-medium">Password</label>
            <input v-model="password" type="password" class="mt-1 w-full border px-3 py-2 rounded focus:outline-none focus:ring-2 focus:ring-indigo-400" required />
          </div>
  
          <!-- Error Message -->
          <div v-if="errorMessage" class="text-red-500 text-sm mb-4">{{ errorMessage }}</div>
  
          <button type="submit" class="w-full py-3 bg-indigo-900 text-white rounded-lg font-semibold hover:bg-indigo-800 transition">
            Sign up
          </button>
        </form>
  
        <p class="mt-4 text-gray-500 text-sm">
          Already have an account?
          <router-link to="/" class="text-indigo-600 font-semibold">Sign in</router-link>
        </p>
      </div>
    </div>
  </template>
  <script setup>
  import { ref } from "vue";
  import { useRouter } from "vue-router";
  import api from "../services/api";
  
  const email = ref("");
  const username = ref("");
  const firstName = ref("");
  const lastName = ref("");
  const password = ref("");
  const errorMessage = ref("");
  
  const router = useRouter(); // pour rediriger après inscription
  
  const register = async () => {
    try {
      const response = await api.post("/register", {
        email: email.value,
        username: username.value,
        firstName: firstName.value,
        lastName: lastName.value,
        passwordHash: password.value  // ton backend attend "passwordHash"
      });
  
      // Si inscription réussie, redirige vers dashboard
      router.push("/dashboard");
    } catch (err) {
      errorMessage.value = err.response?.data || err.message;
    }
  };
  </script>
  