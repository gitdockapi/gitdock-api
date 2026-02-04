<template>
  <div class="min-h-screen flex flex-col items-center justify-center bg-gray-50">
    <div class="w-96 bg-white p-8 rounded-xl shadow-lg text-center">
      <h1 class="text-2xl font-bold mb-4">Réinitialiser le mot de passe</h1>

      <input
        v-model="newPassword"
        type="password"
        placeholder="Nouveau mot de passe"
        class="mb-4 w-full border px-3 py-2 rounded focus:outline-none focus:ring-2 focus:ring-indigo-400"
      />

      <button
        @click="submitResetPassword"
        class="w-full py-2 bg-indigo-900 text-white rounded font-semibold hover:bg-indigo-800 transition"
      >
        Réinitialiser
      </button>

      <p
        v-if="message"
        :class="{'text-green-600': success, 'text-red-500': !success}"
        class="mt-4"
      >
        {{ message }}
      </p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import { useRoute, useRouter } from "vue-router";
import api from "../services/api";

const route = useRoute();
const router = useRouter();

const token = ref("");
const newPassword = ref("");
const message = ref("");
const success = ref(false);

onMounted(() => {
  token.value = route.query.token || "";
  if (!token.value) {
    message.value = "Token manquant dans l'URL";
    success.value = false;
  }
});

const submitResetPassword = async () => {
  try {
    const response = await api.post(`/changemdp?token=${token.value}&newPassword=${newPassword.value}`);
    message.value = response.data;
    success.value = true;
    setTimeout(() => router.push("/login"), 2000);
  } catch (err) {
    message.value = err.response?.data || err.message;
    success.value = false;
  }
};
</script>
