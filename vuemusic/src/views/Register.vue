<template>
  <v-container fluid fill-height class="register-container">
    <v-layout align-center justify-center>
      <v-card class="register-card" elevation="8">
        <v-card-title class="text-h4 text-center py-4">
          <v-icon large color="primary">mdi-account-plus</v-icon>
          <span class="ml-2">注册</span>
        </v-card-title>
        <v-card-text>
          <v-form ref="registerForm" v-model="valid" lazy-validation>
            <v-text-field
              v-model="username"
              :rules="usernameRules"
              label="用户名"
              placeholder="请输入用户名"
              prepend-icon="mdi-account"
              required
              outlined
              dense
              class="mb-4"
            ></v-text-field>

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

            <v-text-field
              v-model="confirmPassword"
              :rules="confirmPasswordRules"
              label="确认密码"
              placeholder="请再次输入密码"
              prepend-icon="mdi-lock-check"
              type="password"
              required
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <v-btn
              block
              color="primary"
              large
              @click="register"
              :disabled="!valid"
            >
              注册
            </v-btn>

            <v-divider class="my-4"></v-divider>

            <div class="text-center">
              <span class="mr-2">已经有账号？</span>
              <router-link to="/login" class="text-primary">登录</router-link>
            </div>
          </v-form>
        </v-card-text>
      </v-card>
    </v-layout>
  </v-container>
</template>

<script>
export default {
  name: 'Register',
  data() {
    return {
      username: '',
      email: '',
      password: '',
      confirmPassword: '',
      valid: false,
      usernameRules: [
        v => !!v || '用户名不能为空',
        v => v.length >= 3 || '用户名长度不能少于3位'
      ],
      emailRules: [
        v => !!v || '邮箱不能为空',
        v => /^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,4}$/i.test(v) || '邮箱格式不正确'
      ],
      passwordRules: [
        v => !!v || '密码不能为空',
        v => v.length >= 6 || '密码长度不能少于6位'
      ],
      confirmPasswordRules: [
        v => !!v || '请确认密码',
        v => v === this.password || '两次输入的密码不一致'
      ]
    }
  },
  methods: {
    register() {
      if (this.$refs.registerForm.validate()) {
        // 这里将替换为实际的注册API调用
        this.$store.dispatch('register', {
          username: this.username,
          email: this.email,
          password: this.password
        })
          .then(() => {
            this.$store.dispatch('showSnackbar', {
              text: '注册成功，请登录',
              timeout: 5000
            })
            this.$router.push('/login')
          })
          .catch(error => {
            this.$store.dispatch('showSnackbar', {
              text: '注册失败：' + error.message,
              timeout: 5000
            })
          })
      }
    }
  }
}
</script>

<style scoped>
.register-container {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.register-card {
  max-width: 400px;
  width: 100%;
  border-radius: 12px;
}
</style>