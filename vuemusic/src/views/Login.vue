<template>
  <v-container fluid fill-height class="login-container">
    <v-layout align-center justify-center>
      <v-card class="login-card" elevation="8">
        <v-card-title class="text-h4 text-center py-4">
          <v-icon large color="primary">mdi-login</v-icon>
          <span class="ml-2">登录</span>
        </v-card-title>
        <v-card-text>
          <v-form ref="loginForm" v-model="valid" lazy-validation>
            <v-text-field
              v-model="email"
              :rules="emailRules"
              label="邮箱"
              placeholder="请输入邮箱"
              prepend-icon="mdi-email"
              required
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <v-text-field
              v-model="password"
              :rules="passwordRules"
              label="密码"
              placeholder="请输入密码"
              prepend-icon="mdi-lock"
              type="password"
              required
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <v-checkbox
              v-model="rememberMe"
              label="记住我"
              color="primary"
              class="mb-4"
            ></v-checkbox>

            <v-btn
              block
              color="primary"
              large
              @click="login"
              :disabled="!valid"
            >
              登录
            </v-btn>

            <v-divider class="my-4"></v-divider>

            <div class="text-center">
              <span class="mr-2">还没有账号？</span>
              <router-link to="/register" class="text-primary">注册</router-link>
            </div>
          </v-form>
        </v-card-text>
      </v-card>
    </v-layout>
  </v-container>
</template>

<script>
export default {
  name: 'Login',
  data() {
    return {
      email: '',
      password: '',
      rememberMe: false,
      valid: false,
      emailRules: [
        v => !!v || '邮箱不能为空',
        v => /^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,4}$/i.test(v) || '邮箱格式不正确'
      ],
      passwordRules: [
        v => !!v || '密码不能为空',
        v => v.length >= 6 || '密码长度不能少于6位'
      ]
    }
  },
  methods: {
    login() {
      if (this.$refs.loginForm.validate()) {
        // 这里将替换为实际的登录API调用
        this.$store.dispatch('login', { email: this.email, password: this.password })
          .then(() => {
            this.$router.push('/profile')
          })
          .catch(error => {
            this.$store.dispatch('showSnackbar', {
              text: '登录失败：' + error.message,
              timeout: 5000
            })
          })
      }
    }
  }
}
</script>

<style scoped>
.login-container {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-card {
  max-width: 400px;
  width: 100%;
  border-radius: 12px;
}
</style>