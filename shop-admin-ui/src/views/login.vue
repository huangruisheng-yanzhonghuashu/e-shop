<template>
  <div class="login-container">
    <!-- 左侧品牌展示区域 -->
    <div class="brand-section">
      <div class="brand-content">
        <div class="brand-logo">
          <svg-icon icon-class="shopping" class="logo-icon" />
          <span class="brand-name">Shop</span>
        </div>
        
        <div class="brand-hero">
          <h1 class="hero-title">电商自动化运营平台</h1>
          <p class="hero-subtitle">智能化数据分析 · 自动化运营流程 · 一站式管理平台</p>
        </div>
        
        <div class="feature-list">
          <div class="feature-item">
            <div class="feature-icon">
              <svg-icon icon-class="chart" />
            </div>
            <div class="feature-text">
              <h3>数据分析</h3>
              <p>实时监控销售数据，智能分析趋势</p>
            </div>
          </div>
          
          <div class="feature-item">
            <div class="feature-icon">
              <svg-icon icon-class="video" />
            </div>
            <div class="feature-text">
              <h3>视频管理</h3>
              <p>批量处理视频素材，自动生成内容</p>
            </div>
          </div>
          
          <div class="feature-item">
            <div class="feature-icon">
              <svg-icon icon-class="goods" />
            </div>
            <div class="feature-text">
              <h3>商品管理</h3>
              <p>多平台商品同步，库存统一管理</p>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 左侧底部装饰 -->
      <div class="brand-decoration">
        <div class="decoration-circle"></div>
        <div class="decoration-grid"></div>
      </div>
    </div>
    
    <!-- 右侧登录表单区域 -->
    <div class="login-section">
      <div class="login-card">
        <div class="login-header">
          <h2 class="login-title">欢迎回来</h2>
          <p class="login-subtitle">请登录您的账号以继续</p>
        </div>
        
        <el-form ref="loginRef" :model="loginForm" :rules="loginRules" class="login-form">
          <el-form-item prop="username">
            <div class="input-wrapper">
              <svg-icon icon-class="user" class="input-icon" />
              <el-input
                v-model="loginForm.username"
                type="text"
                size="large"
                auto-complete="off"
                placeholder="请输入账号"
                class="custom-input"
              />
            </div>
          </el-form-item>
          
          <el-form-item prop="password">
            <div class="input-wrapper">
              <svg-icon icon-class="password" class="input-icon" />
              <el-input
                v-model="loginForm.password"
                type="password"
                size="large"
                auto-complete="off"
                placeholder="请输入密码"
                class="custom-input"
                @keyup.enter="handleLogin"
              />
            </div>
          </el-form-item>
          
          <el-form-item prop="code" v-if="captchaEnabled">
            <div class="code-wrapper">
              <div class="input-wrapper code-input">
                <svg-icon icon-class="validCode" class="input-icon" />
                <el-input
                  v-model="loginForm.code"
                  size="large"
                  auto-complete="off"
                  placeholder="请输入验证码"
                  class="custom-input"
                  @keyup.enter="handleLogin"
                />
              </div>
              <div class="login-code">
                <img :src="codeUrl" @click="getCode" class="login-code-img" />
              </div>
            </div>
          </el-form-item>
          
          <div class="form-options">
            <el-checkbox v-model="loginForm.rememberMe" class="remember-checkbox">
              记住密码
            </el-checkbox>
            <a href="#" class="forgot-link">忘记密码？</a>
          </div>
          
          <el-form-item>
            <el-button
              :loading="loading"
              size="large"
              type="primary"
              class="login-button"
              @click.prevent="handleLogin"
            >
              <span v-if="!loading">登 录</span>
              <span v-else>登录中...</span>
            </el-button>
          </el-form-item>
          
          <div class="register-link" v-if="register">
            还没有账号？<router-link class="link-type" :to="'/register'">立即注册</router-link>
          </div>
        </el-form>
      </div>
      
      <!-- 右侧底部版权 -->
      <div class="login-footer">
        <span>{{ footerContent }}</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { getCodeImg } from "@/api/login"
import Cookies from "js-cookie"
import { encrypt, decrypt } from "@/utils/jsencrypt"
import useUserStore from '@/store/modules/user'
import defaultSettings from '@/settings'

const title = import.meta.env.VITE_APP_TITLE
const footerContent = defaultSettings.footerContent
const userStore = useUserStore()
const route = useRoute()
const router = useRouter()
const { proxy } = getCurrentInstance()

const loginForm = ref({
  username: "admin",
  password: "admin123",
  rememberMe: false,
  code: "",
  uuid: ""
})

const loginRules = {
  username: [{ required: true, trigger: "blur", message: "请输入您的账号" }],
  password: [{ required: true, trigger: "blur", message: "请输入您的密码" }],
  code: [{ required: true, trigger: "change", message: "请输入验证码" }]
}

const codeUrl = ref("")
const loading = ref(false)
const captchaEnabled = ref(true)
const register = ref(false)
const redirect = ref(undefined)

watch(route, (newRoute) => {
    redirect.value = newRoute.query && newRoute.query.redirect
}, { immediate: true })

function handleLogin() {
  proxy.$refs.loginRef.validate(valid => {
    if (valid) {
      loading.value = true
      if (loginForm.value.rememberMe) {
        Cookies.set("username", loginForm.value.username, { expires: 30 })
        Cookies.set("password", encrypt(loginForm.value.password), { expires: 30 })
        Cookies.set("rememberMe", loginForm.value.rememberMe, { expires: 30 })
      } else {
        Cookies.remove("username")
        Cookies.remove("password")
        Cookies.remove("rememberMe")
      }
      userStore.login(loginForm.value).then(() => {
        const query = route.query
        const otherQueryParams = Object.keys(query).reduce((acc, cur) => {
          if (cur !== "redirect") {
            acc[cur] = query[cur]
          }
          return acc
        }, {})
        router.push({ path: redirect.value || "/", query: otherQueryParams })
      }).catch(() => {
        loading.value = false
        if (captchaEnabled.value) {
          getCode()
        }
      })
    }
  })
}

function getCode() {
  getCodeImg().then(res => {
    captchaEnabled.value = res.captchaEnabled === undefined ? true : res.captchaEnabled
    if (captchaEnabled.value) {
      codeUrl.value = "data:image/gif;base64," + res.img
      loginForm.value.uuid = res.uuid
    }
  })
}

function getCookie() {
  const username = Cookies.get("username")
  const password = Cookies.get("password")
  const rememberMe = Cookies.get("rememberMe")
  loginForm.value = {
    username: username === undefined ? loginForm.value.username : username,
    password: password === undefined ? loginForm.value.password : decrypt(password),
    rememberMe: rememberMe === undefined ? false : Boolean(rememberMe)
  }
}

getCode()
getCookie()
</script>

<style lang='scss' scoped>
.login-container {
  display: flex;
  min-height: 100vh;
  font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
}

/* 左侧品牌区域 - 50% */
.brand-section {
  width: 50%;
  background: linear-gradient(135deg, #1C1C1C 0%, #232323 100%);
  display: flex;
  flex-direction: column;
  justify-content: center;
  padding: 60px 80px;
  position: relative;
  overflow: hidden;
}

.brand-content {
  position: relative;
  z-index: 2;
  max-width: 520px;
}

.brand-logo {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 48px;
}

.logo-icon {
  font-size: 40px;
  color: #3ECF8E;
}

.brand-name {
  font-size: 32px;
  font-weight: 700;
  color: #FFFFFF;
  letter-spacing: -1px;
}

.brand-hero {
  margin-bottom: 48px;
}

.hero-title {
  font-size: 42px;
  font-weight: 700;
  color: #FFFFFF;
  margin: 0 0 16px 0;
  line-height: 1.2;
  letter-spacing: -0.5px;
}

.hero-subtitle {
  font-size: 18px;
  color: #6B6B6B;
  margin: 0;
  line-height: 1.6;
}

/* 特性列表 */
.feature-list {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.feature-item {
  display: flex;
  align-items: flex-start;
  gap: 16px;
}

.feature-icon {
  width: 48px;
  height: 48px;
  background: rgba(62, 207, 142, 0.1);
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  
  :deep(svg) {
    font-size: 24px;
    color: #3ECF8E;
  }
}

.feature-text {
  h3 {
    font-size: 16px;
    font-weight: 600;
    color: #FFFFFF;
    margin: 0 0 6px 0;
  }
  
  p {
    font-size: 14px;
    color: #6B6B6B;
    margin: 0;
    line-height: 1.5;
  }
}

/* 左侧装饰 */
.brand-decoration {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  pointer-events: none;
  overflow: hidden;
}

.decoration-circle {
  position: absolute;
  width: 600px;
  height: 600px;
  border-radius: 50%;
  background: radial-gradient(circle, rgba(62, 207, 142, 0.08) 0%, transparent 70%);
  top: -200px;
  right: -200px;
}

.decoration-grid {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  height: 300px;
  background-image: 
    linear-gradient(rgba(62, 207, 142, 0.03) 1px, transparent 1px),
    linear-gradient(90deg, rgba(62, 207, 142, 0.03) 1px, transparent 1px);
  background-size: 40px 40px;
  mask-image: linear-gradient(to top, black 0%, transparent 100%);
  -webkit-mask-image: linear-gradient(to top, black 0%, transparent 100%);
}

/* 右侧登录区域 - 50% */
.login-section {
  width: 50%;
  background: #1C1C1C;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 40px;
  position: relative;
}

.login-card {
  background: #232323;
  border-radius: 12px;
  padding: 40px;
  width: 100%;
  max-width: 400px;
  border: 1px solid #2E2E2E;
  box-shadow: 0 25px 80px rgba(0, 0, 0, 0.5);
  animation: slideUp 0.5s ease-out;
}

@keyframes slideUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.login-header {
  text-align: center;
  margin-bottom: 32px;
}

.login-title {
  font-size: 24px;
  font-weight: 700;
  color: #FFFFFF;
  margin: 0 0 8px 0;
}

.login-subtitle {
  font-size: 14px;
  color: #6B6B6B;
  margin: 0;
}

/* 表单样式 */
.login-form {
  :deep(.el-form-item) {
    margin-bottom: 16px;
    
    &:last-child {
      margin-bottom: 0;
    }
  }
}

.input-wrapper {
  position: relative;
  display: flex;
  align-items: center;
  
  .input-icon {
    position: absolute;
    left: 16px;
    font-size: 18px;
    color: #6B6B6B;
    z-index: 1;
    transition: color 0.2s;
  }
  
  &:focus-within .input-icon {
    color: #3ECF8E;
  }
}

:deep(.custom-input) {
  width: 100%;
  
  .el-input__wrapper {
    padding: 0 16px 0 44px;
    height: 48px;
    border-radius: 6px;
    box-shadow: 0 0 0 1px #3E3E3E inset;
    background: #2E2E2E;
    transition: all 0.2s;
    
    &:hover {
      box-shadow: 0 0 0 1px #4E4E4E inset;
    }
    
    &.is-focus {
      box-shadow: 0 0 0 2px #3ECF8E inset, 0 0 0 4px rgba(62, 207, 142, 0.1);
    }
  }
  
  .el-input__inner {
    font-size: 15px;
    color: #FFFFFF;
    font-weight: 400;
    
    &::placeholder {
      color: #6B6B6B;
    }
  }
}

/* 验证码区域 */
.code-wrapper {
  display: flex;
  gap: 12px;
  
  .code-input {
    flex: 1;
  }
  
  .login-code {
    width: 120px;
    height: 48px;
    border-radius: 6px;
    overflow: hidden;
    box-shadow: 0 0 0 1px #3E3E3E inset;
    cursor: pointer;
    transition: all 0.2s;
    background: #2E2E2E;
    
    &:hover {
      box-shadow: 0 0 0 2px #3ECF8E inset;
    }
    
    .login-code-img {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }
  }
}

/* 表单选项 */
.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin: 8px 0 24px;
}

.remember-checkbox {
  :deep(.el-checkbox__label) {
    font-size: 14px;
    color: #B4B4B4;
  }
  
  :deep(.el-checkbox__input) {
    .el-checkbox__inner {
      background-color: #2E2E2E;
      border-color: #3E3E3E;
      width: 16px;
      height: 16px;
      
      &::after {
        border-color: #1C1C1C;
      }
    }
    
    &.is-checked .el-checkbox__inner {
      background-color: #3ECF8E;
      border-color: #3ECF8E;
    }
    
    &.is-focus .el-checkbox__inner {
      box-shadow: 0 0 0 3px rgba(62, 207, 142, 0.15);
    }
  }
}

.forgot-link {
  font-size: 14px;
  color: #3ECF8E;
  text-decoration: none;
  transition: all 0.2s;
  font-weight: 500;
  
  &:hover {
    color: #3DD68C;
    text-decoration: underline;
  }
}

/* 登录按钮 */
.login-button {
  width: 100%;
  height: 48px;
  font-size: 15px;
  font-weight: 600;
  border-radius: 6px;
  background: #3ECF8E;
  border: none;
  color: #1C1C1C;
  box-shadow: 0 4px 14px rgba(62, 207, 142, 0.3);
  transition: all 0.2s;
  
  &:hover {
    background: #3DD68C;
    transform: translateY(-1px);
    box-shadow: 0 8px 24px rgba(62, 207, 142, 0.4);
  }
  
  &:active {
    background: #2EBF7E;
    transform: translateY(0);
  }
}

/* 注册链接 */
.register-link {
  text-align: center;
  margin-top: 24px;
  font-size: 14px;
  color: #6B6B6B;
  
  .link-type {
    color: #3ECF8E;
    text-decoration: none;
    font-weight: 500;
    transition: color 0.2s;
    
    &:hover {
      color: #3DD68C;
      text-decoration: underline;
    }
  }
}

/* 底部版权 */
.login-footer {
  position: absolute;
  bottom: 24px;
  left: 0;
  right: 0;
  text-align: center;
  color: #6B6B6B;
  font-size: 13px;
}

/* 响应式适配 */
@media screen and (max-width: 1200px) {
  .brand-section {
    padding: 40px 60px;
  }
  
  .hero-title {
    font-size: 36px;
  }
}

@media screen and (max-width: 1024px) {
  .brand-section {
    padding: 40px;
  }
  
  .hero-title {
    font-size: 28px;
  }
  
  .hero-subtitle {
    font-size: 16px;
  }
  
  .feature-list {
    gap: 16px;
  }
}

@media screen and (max-width: 768px) {
  .login-container {
    flex-direction: column;
  }
  
  .brand-section {
    display: none;
  }
  
  .login-section {
    width: 100%;
    min-height: 100vh;
    padding: 20px;
  }
  
  .login-card {
    max-width: 100%;
  }
}
</style>
