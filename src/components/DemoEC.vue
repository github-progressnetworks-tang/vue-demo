    <template>
        <div>
            <div :class="['connection-status', connectionStatus]">
                <span v-if="connectionStatus === 'connected'">接続されました</span>
                <span v-else-if="connectionStatus === 'disconnected'">接続失敗しました</span>
                <span v-else>接続確認中...</span>
            </div>
            <div>
                <input v-model="username" placeholder="アカウント" />
                <input v-model="password" type="password" placeholder="パスワード" />
                <button class="login-btn" @click="handleLogin" :disabled="isCheckingConnection || !isFormValid">ログイン</button>
                <button class="clear-btn" @click="clearFields">クリア</button>
            </div>
            <div v-if="message">{{ message }}</div>
            <div v-show="isUserLoggedIn">
                <input v-model="newPassword" type="password" placeholder="新しいパスワード" />
                <button class="change-btn" @click="handleChangePwd" :disabled="!isUserLoggedIn">パスワード変更</button>
            </div>
        </div>
    </template>
    <script setup>
        import { ref, computed, onMounted} from 'vue';
        import axios from 'axios';

        const username = ref('');
        const password = ref('');
        const newPassword = ref('');
        const message = ref('');
        const messageType = ref('');
        const connectionStatus = ref('checking');
        const isCheckingConnection = ref(false);
        const isUserLoggedIn = ref(false);
        const userform = ref({
            username: '',
            password: '',
        });

        const isFormValid = computed(() => {
        return username.value.trim() !== '' && password.value.trim() !== '';
        });

        const checkConnection = async () => {
        isCheckingConnection.value = true;
        connectionStatus.value = 'checking';
        message.value = '';

        try {
            const response = await axios.get('http://localhost:8080/api/users/health', {
            timeout: 5000
            });
            
            if (response.status === 200) {
            connectionStatus.value = 'connected';
            message.value = '接続に成功しました。';
            return true;
            } else {
            connectionStatus.value = 'disconnected';
            message.value = '接続失敗: サーバーは応答しましたが、エラー状態です。';
            messageType.value = 'error';
            return false;
            }
        } catch (error) {
            connectionStatus.value = 'disconnected';
            if (error.response) {
                if(error.response.status === 404) {
                    message.value = 'サーバーが見つかりません。';
                }else if(error.response.status === 503) {
                    message.value = 'データベースとの接続が失敗しました。';
                } else {
                    message.value = `エラー: ${error.response.status} - ${error.response.data}`;
                }
            } else {
                message.value = "接続エラー: " + error.message;
            }
            messageType.value = 'error';
            return false;
        } finally {
            isCheckingConnection.value = false;
        }
        };

        const handleLogin = async () => {
        const isConnected = await checkConnection();
        
        if (!isConnected) {
            return;
        }
        
        try {
            const response = await axios.post('http://localhost:8080/api/users/login', {
            username: username.value,
            password: password.value
            });
            message.value = `${response.data.username}様、お帰りなさい。`;
            messageType.value = 'success';
            isUserLoggedIn.value = true;
            userform.value.username = username.value;
            userform.value.password = password.value;

        } catch (error) {
            if (error.response) {
            message.value = error.response.data;
            } else {
            message.value = "エラーが発生しました";
            }
            messageType.value = 'error';
        }
        };

        const handleChangePwd =  async () => {
            const isConnected = await checkConnection();
        
            if (!isConnected) {
                return;
            }
            if (!isUserLoggedIn.value) {
                message.value = '先にログインしてください。';
                messageType.value = 'error';
                return;
            }
            if (!newPassword.value.trim()) {
                message.value = '新しいパスワードを入力してください。';
                messageType.value = 'error';
                return;
            }
            try {
                const response = await axios.post('http://localhost:8080/api/users/change', {
                    username: userform.value.username,
                    password: newPassword.value
                });
                message.value = `${response.data.username}様、パスワードが変更されました。`;
                messageType.value = 'success';
                userform.value.password = newPassword.value;
                newPassword.value = '';
            } catch (error) {
                if (error.response && error.response.data && error.response.data.message) {
                    message.value = error.response.data.message;
                } else {
                    message.value = "エラーが発生しました";
                }
                messageType.value = 'error';
            }
        }
    

        const clearFields = () => {
        userform.value.username = '';
        userform.value.password = '';
        message.value = '';
        messageType.value = '';
        };



        onMounted(() => {
        checkConnection();
        });

    </script>
    <style scoped>
        .connection-status {
        transition: all 0.3s ease;
        }

        .disconnected {
        animation: pulse 1.5s infinite;
        }

        .login-form {
        display: flex;
        flex-direction: column;
        gap: 20px;
        }

        .form-group {
        display: flex;
        flex-direction: column;
        gap: 8px;
        }


        input {
        transition: all 0.3s ease;
        }

        button:disabled {
        opacity: 0.6;
        cursor: not-allowed;
        transform: none !important;
        box-shadow: none !important;
        }


        @keyframes pulse {
        0% { opacity: 1; }
        50% { opacity: 0.7; }
        100% { opacity: 1; }
        }
    </style>