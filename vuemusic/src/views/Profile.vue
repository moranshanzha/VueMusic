<template>
  <v-container fluid class="profile-container">
    <v-layout align-center justify-center>
      <v-card class="profile-card" elevation="8">
        <v-card-title class="text-h4 text-center py-4">
          <v-icon large color="primary">mdi-account-circle</v-icon>
          <span class="ml-2">个人中心</span>
        </v-card-title>
        <v-card-text>
          <v-form ref="profileForm" v-model="valid" lazy-validation>
            <v-text-field
              v-model="user.username"
              :rules="usernameRules"
              label="用户名"
              prepend-icon="mdi-account"
              required
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <v-text-field
              v-model="user.email"
              :rules="emailRules"
              label="邮箱"
              prepend-icon="mdi-email"
              required
              outlined
              dense
              class="mb-4"
              readonly
            ></v-text-field>

            <v-text-field
              v-model="user.phone"
              :rules="phoneRules"
              label="手机号码"
              placeholder="请输入手机号码"
              prepend-icon="mdi-phone"
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <v-text-field
              v-model="user.address"
              label="地址"
              placeholder="请输入地址"
              prepend-icon="mdi-map-marker"
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <v-text-field
              v-model="newPassword"
              :rules="newPasswordRules"
              label="新密码"
              placeholder="请输入新密码（可选）"
              prepend-icon="mdi-lock"
              type="password"
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <v-text-field
              v-model="confirmNewPassword"
              :rules="confirmNewPasswordRules"
              label="确认新密码"
              placeholder="请再次输入新密码"
              prepend-icon="mdi-lock-check"
              type="password"
              outlined
              dense
              class="mb-4"
            ></v-text-field>

            <div class="text-right">
              <v-btn
                color="primary"
                @click="updateProfile"
                :disabled="!valid"
                class="mr-2"
              >
                保存修改
              </v-btn>
              <v-btn
                color="error"
                @click="resetForm"
              >
                重置
              </v-btn>
            </div>
          </v-form>
        </v-card-text>
      </v-card>
    </v-layout>
  </v-container>
</template>

<script>
export default {
  name: 'Profile',
  data() {
    return {
      user: {
        username: '',
        email: '',
        phone: '',
        address: ''
      },
      newPassword: '',
      confirmNewPassword: '',
      valid: false,
      usernameRules: [
        v => !!v || '用户名不能为空',
        v => v.length >= 3 || '用户名长度不能少于3位'
      ],
      emailRules: [
        v => !!v || '邮箱不能为空',
        v => /^[A-Z0-9._%+-]+@[A-Z0-9.-]+\.[A-Z]{2,4}$/i.test(v) || '邮箱格式不正确'
      ],
      phoneRules: [
        v => !v || /^1[3456789]\d{9}$/.test(v) || '手机号码格式不正确'
      ],
      newPasswordRules: [
        v => !v || v.length >= 6 || '新密码长度不能少于6位'
      ],
      confirmNewPasswordRules: [
        v => !v || v === this.newPassword || '两次输入的新密码不一致'
      ]
    }
  },
  mounted() {
    // 从store中获取用户信息
    this.user = { ...this.$store.state.userInfo }
  },
  methods: {
    updateProfile() {
      if (this.$refs.profileForm.validate()) {
        // 这里将替换为实际的更新API调用
        const updateData = { ...this.user }
        if (this.newPassword) {
          updateData.newPassword = this.newPassword
        }
        this.$store.dispatch('updateProfile', updateData)
          .then(() => {
            this.$store.dispatch('showSnackbar', {
              text: '个人信息更新成功',
              timeout: 5000
            })
            this.resetForm()
          })
          .catch(error => {
            this.$store.dispatch('showSnackbar', {
              text: '更新失败：' + error.message,
              timeout: 5000
            })
          })
      }
    },
    resetForm() {
      this.user = { ...this.$store.state.userInfo }
      this.newPassword = ''
      this.confirmNewPassword = ''
      this.$refs.profileForm.reset()
    }
  }
}
</script>

<style scoped>
.profile-container {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
  min-height: 100vh;
  padding: 20px;
}

.profile-card {
  max-width: 600px;
  width: 100%;
  border-radius: 12px;
}
</style>