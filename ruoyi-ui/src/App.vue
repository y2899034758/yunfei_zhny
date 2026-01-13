<template>
  <div id="app">
    <transition name="fade-slide" mode="out-in">
    <router-view />
    </transition>
    <theme-picker />
  </div>
</template>

<script>
import ThemePicker from "@/components/ThemePicker"

export default {
  name: "App",
  components: { ThemePicker }
}
</script>
<style scoped>
#app .theme-picker {
  display: none;
}
</style>
