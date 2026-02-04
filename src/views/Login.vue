<template>
  <div
    class="min-h-screen flex flex-col items-center
           bg-[radial-gradient(#e5e7eb_1px,transparent_1px)]
           bg-[size:20px_20px] bg-gray-50"
  >
    <!-- HEADER -->
    <header class="flex justify-between items-center w-full px-10 py-5">
      <div class="flex items-center gap-2 font-bold text-indigo-900 text-xl">
        ⬛ GITDOCK
      </div>

      <nav class="flex gap-6">
        <a href="#" class="text-gray-500 font-medium">Documentation</a>
        <a href="#" class="text-gray-500 font-medium">Pricing</a>
        <a
          href="#"
          class="border border-indigo-200 px-3 py-1 rounded text-indigo-900 font-medium"
        >
          Contact Sales
        </a>
      </nav>
    </header>

    <!-- CARD -->
    <div class="mt-16 w-96 bg-white p-8 rounded-xl shadow-lg text-center">
      <h1 class="text-2xl font-bold mb-2">Sign in</h1>
      <p class="text-gray-500 mb-5">Modern Git contribution management</p>

      <!-- Social Buttons -->
      <div class="flex flex-col gap-3 mb-5">
        <button class="bg-black text-white py-2 rounded font-semibold">
          Continue with GitHub
        </button>
        <button
          class="border border-orange-500 text-orange-500 py-2 rounded font-semibold bg-white"
        >
          Continue with GitLab
        </button>
        <button class="bg-blue-800 text-white py-2 rounded font-semibold">
          Continue with Bitbucket
        </button>
      </div>

      <!-- Separator -->
      <div class="flex items-center text-gray-400 text-xs mb-4">
        <span class="flex-1 border-t"></span>
        <span class="px-2">OR USE EMAIL</span>
        <span class="flex-1 border-t"></span>
      </div>

      <!-- Form -->
      <form @submit.prevent="login">
        <div class="mb-4 text-left">
          <label class="text-gray-600 text-sm font-medium">Work Email</label>
          <input
            v-model="email"
            type="email"
            placeholder="name@company.com"
            class="mt-1 w-full border px-3 py-2 rounded
                   focus:outline-none focus:ring-2 focus:ring-indigo-400"
          />
        </div>

        <div class="mb-4 text-left">
          <label class="text-gray-600 text-sm font-medium">Password</label>
          <input
            v-model="password"
            type="password"
            class="mt-1 w-full border px-3 py-2 rounded
                   focus:outline-none focus:ring-2 focus:ring-indigo-400"
          />
        </div>

        <!-- Lien Mot de passe oublié -->
        <router-link
          to="/forgotpassword"
          class="text-right text-indigo-600 text-xs mb-4 block hover:underline"
        >
          Forgot password?
        </router-link>

        <button
          type="submit"
          class="w-full py-3 bg-indigo-900 text-white
                 rounded-lg font-semibold hover:bg-indigo-800 transition"
        >
          Sign in to Account
        </button>

        <!-- Message backend -->
        <p
          v-if="message"
          :class="{'text-green-600': success, 'text-red-500': !success}"
          class="mt-2"
        >
          {{ message }}
        </p>
      </form>

      <p class="mt-4 text-gray-500 text-sm">
        Don’t have an account?
        <router-link to="/register" class="text-indigo-600 font-semibold">
          Get started for free
        </router-link>
      </p>
    </div>

    <!-- FOOTER -->
    <footer class="text-center text-gray-400 mt-10 text-xs">
      <div class="flex justify-center gap-4 mb-2">
        <a href="#">Privacy Policy</a>
        <a href="#">Terms</a>
        <a href="#">Security</a>
        <a href="#">Status</a>
      </div>
      <p>© 2024 GITDOCK INC. STANDARD PROFESSIONAL EDITION</p>
    </footer>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import api from '../services/api'; // Axios configuré avec baseURL

const email = ref('');
const password = ref('');
const message = ref('');

const login = async () => {
  try {
    const response = await api.post('/login', {
      email: email.value,
      password: password.value
    });

    if (response.data.status === "OK") {
      // Stocker le JWT dans localStorage
      localStorage.setItem("token", response.data.token);

      // Rediriger vers dashboard
      window.location.href = '/dashboard';
    } else {
      message.value = response.data.message;
    }
  } catch (err) {
    message.value = err.response?.data?.message || err.message;
  }
};
</script>
