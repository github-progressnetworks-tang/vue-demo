<template>
    <div>
        <h1>デモ</h1>
        <h3 :style="{ color: 'blue' }">数字入力デモ</h3>
        <Demo1 class="styleType" />
        <h3 :style="{ color: 'blue' }">情報提出デモ</h3>
        <Demo2 class="styleType" />
    </div>
</template>

<script setup>
import Demo1 from '@/components/Demo1.vue';
import Demo2 from '@/components/Demo2.vue';
</script>