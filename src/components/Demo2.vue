<template>
    <div>
        <form @submit.prevent="handleSubmit">
            <div>
                <label>テキスト入力：</label>
                <input v-model="form.text" type="text" />
            </div>
            <div>
                <label>多くのテキスト入力：</label>
                <textarea v-model="form.textarea"></textarea>
            </div>
            <div>
                <label>一つ選択のみ：</label>
                <input type="radio" value="A" v-model="form.radio" /> A
                <input type="radio" value="B" v-model="form.radio" /> B
            </div>
            <div>
                <label>複数選択：</label>
                <input type="checkbox" value="リンゴ" v-model="form.checkbox" /> リンゴ
                <input type="checkbox" value="バナナ" v-model="form.checkbox" /> バナナ
                <input type="checkbox" value="スイカ" v-model="form.checkbox" /> スイカ
            </div>
            <div>
                <label>以下の内容の中で一つ選択：</label>
                <select v-model="form.select">
                    <option disabled value="">選択してください</option>
                    <option>選択肢1</option>
                    <option>選択肢2</option>
                    <option>選択肢3</option>
                </select>
            </div>
            <div>
                <label>多選択：</label>
                <select v-model="form.multiSelect" multiple>
                    <option>多選択肢1</option>
                    <option>多選択肢2</option>
                    <option>多選択肢3</option>
                </select>
            </div>
            <div>
                <label>数字入力：</label>
                <input v-model.number="form.number" type="number" />
            </div>
            <div>
                <label>スイッチ：</label>
                <input type="checkbox" v-model="form.switch" />
            </div>
            <div>
                <label>日付：</label>
                <input type="date" v-model="form.date" />
            </div>
            <div>
                <label>ファイル：</label>
                <input type="file" @change="handleFileChange" />
            </div>
            <button type="submit">提出</button>
        </form>
        <div v-if="showResult">
            <ul>
                <li>テキスト入力：{{ form.text }}</li>
                <li>多くのテキスト入力：{{ form.textarea }}</li>
                <li>一つ選択のみ：{{ form.radio }}</li>
                <li>複数選択：{{ form.checkbox.join('、') }}</li>
                <li>以下の内容の中で一つ選択：{{ form.select }}</li>
                <li>多選択：{{ form.multiSelect.join('、') }}</li>
                <li>数字入力：{{ form.number }}</li>
                <li>スイッチ：{{ form.switch ? 'オン' : 'オフ' }}</li>
                <li>日付：{{ form.date }}</li>
                <li>ファイル：{{ form.file ? form.file.name : '' }}</li>
            </ul>
        </div>
    </div>
</template>

<script setup>
import { reactive, ref } from 'vue'

const form = reactive({
    text: '',
    textarea: '',
    radio: '',
    checkbox: [],
    select: '',
    multiSelect: [],
    number: null,
    switch: false,
    date: '',
    file: null
})

const showResult = ref(false)

function handleFileChange(e) {
    try {
        form.file = e.target.files[0]
    } catch (error) {
        console.error('ファイルの読み込みに失敗しました:', error)
    }
    
}

function handleSubmit() {
    if (!form.text || !form.textarea || !form.radio || form.checkbox.length === 0 || !form.select || form.multiSelect.length === 0 || form.number === null || !form.date) {
        alert('すべてのフィールドを入力してください。')
        return
    }
    alert('提出成功！')
    showResult.value = true
}
</script>

<style scoped>
form > div {
    margin-bottom: 12px;
}
</style>