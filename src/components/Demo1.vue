<template>
    <div :class="$attrs.class">
        <input v-model.number="inputNumber" type="number" placeholder="数字を入力してください" />
        <button @click="addNumber">数字入力</button>
        <div v-if="state.lastNumber !== null">
            <h3>最近入力した数字：</h3>
            <ul>
                <li>{{ state.lastNumber }}</li>
            </ul>
        </div>
        <div v-else>
            <p :class="$attrs.class">まだ数字が入力されていません。</p>
        </div>
        <div :class="{ active: checkHistory === 'Yes' }" :style="historyStyle">
            <h3>過去に入力した数字：</h3>
            <ul>
                <li v-for="(num, idx) in state.numbers" :key="idx">第{{ idx + 1 }}番目の数字: {{ num }}</li>
            </ul>
        </div> 
        <div v-show="checkHistory === 'No'">
            <h3>入力された数字の結合：</h3>
            <p>{{ settingNumber }}</p>
        </div>
    </div>
</template>

<script setup>
import { ref, reactive } from 'vue';
import { computed } from 'vue';

const inputNumber = ref(null);
const state = reactive({ lastNumber: null, numbers: [] });
const showHistoryList = ref(false);

function addNumber() {
    if (inputNumber.value !== null && inputNumber.value !== '') {
        state.lastNumber = inputNumber.value;
        state.numbers.push(inputNumber.value);
        inputNumber.value = null;
    }
}

const checkHistory = computed(() => {
    return showHistoryList.value && state.numbers.length > 0 ? 'Yes' : 'No';
});

const getNumber = computed({
    get(){
        return inputNumber.value + ',' + state.lastNumber;
    },
    set(newNumber){
        [inputNumber.value, state.lastNumber] = newNumber.split(',');
    }
})

const settingNumber = computed((previous) => {
    if (inputNumber.value < 10) {
        return previous;
    }
    return getNumber.value;
})

const historyStyle = reactive({
  color: 'green',
  fontSize: '30px'
})

</script>
