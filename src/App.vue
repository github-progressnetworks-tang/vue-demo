<script>
import { useRoute } from 'vue-router'

export default {
  props: {
    title: {
      type: String,
      default: 'Vue demo'
    }
  },
  data() {
    return {
      styleObject: {
        color: 'blue',
        fontFamily: 'SimHei, Arial, sans-serif',
      }
    }
  },
  setup() {
    const route = useRoute();
    return {
      route
    }
  },
}
</script>
<template>
  <div class="container">
    <header>
      <h1 :style="styleObject" class="styleType">Vue demo</h1>
    </header>
    <nav>
      <router-link to="/home" class="nav-link" active-class="active">ホーム</router-link>
      <router-link to="/test" class="nav-link" active-class="active">Eclipseプロジェクト</router-link>
    </nav>
    <main>
      <router-view v-slot="{ Component }">
        <Transition :name="$route.meta.transition || 'fade'" mode="out-in">
          <component :is="Component" />
        </Transition>
      </router-view>
    </main>
  </div>
</template>
<style>
.styleType {
  line-height: 2; 
}
</style>
