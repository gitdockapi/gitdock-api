<script setup>
import { ref } from 'vue'
</script>

<template>
  <div class="min-h-screen bg-gray-100">
    <!-- Navbar avec liens router -->
   

    <!-- Ici les composants des routes vont s'afficher -->
    <router-view></router-view>
  </div>
</template>

<style scoped>
/* style simple pour la navbar et la page */
</style>
