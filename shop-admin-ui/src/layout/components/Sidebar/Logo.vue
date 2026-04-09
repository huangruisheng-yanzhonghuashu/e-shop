<template>
  <div class="sidebar-logo-container" :class="{ 'collapse': collapse }">
    <transition name="sidebarLogoFade">
      <router-link :key="collapse ? 'collapse' : 'expand'" class="sidebar-logo-link" to="/">
        <img :src="logo" class="sidebar-logo" />
        <div v-if="!collapse" class="sidebar-title-multiline">
          <span class="sidebar-title-line">电商自动化</span>
          <span class="sidebar-title-line">运营平台</span>
        </div>
      </router-link>
    </transition>
  </div>
</template>

<script setup>
import logo from '@/assets/logo/logo.svg'
import useSettingsStore from '@/store/modules/settings'
import variables from '@/assets/styles/variables.module.scss'

defineProps({
  collapse: {
    type: Boolean,
    required: true
  }
})

const title = import.meta.env.VITE_APP_TITLE
const settingsStore = useSettingsStore()
const sideTheme = computed(() => settingsStore.sideTheme)

// 获取Logo背景色
const getLogoBackground = computed(() => {
  if (settingsStore.isDark) {
    return 'var(--sidebar-bg)'
  }
  if (settingsStore.navType == 3) {
    return variables.menuLightBg
  }
  return sideTheme.value === 'theme-dark' ? variables.menuBg : variables.menuLightBg
})

// 获取Logo文字颜色
const getLogoTextColor = computed(() => {
  if (settingsStore.isDark) {
    return 'var(--sidebar-text)'
  }
  if (settingsStore.navType == 3) {
    return variables.menuLightText
  }
  return sideTheme.value === 'theme-dark' ? '#fff' : variables.menuLightText
})
</script>

<style lang="scss" scoped>
.sidebarLogoFade-enter-active {
  transition: opacity 1.5s;
}

.sidebarLogoFade-enter,
.sidebarLogoFade-leave-to {
  opacity: 0;
}

.sidebar-logo-container {
  position: relative;
  height: 56px;
  background: v-bind(getLogoBackground);
  overflow: visible;

    & .sidebar-logo-link {
    height: 100%;
    width: 100%;
    display: flex !important;
    flex-direction: row;
    align-items: center;
    justify-content: flex-start;
    padding-left: 16px;
    box-sizing: border-box;

    & .sidebar-logo {
      width: 34px;
      height: 34px;
      margin-right: 10px;
      flex-shrink: 0;
      border-radius: 6px;
    }

    & .sidebar-title {
      margin: 0;
      color: v-bind(getLogoTextColor);
      font-weight: 600;
      font-size: 14px;
      font-family: Avenir, Helvetica Neue, Arial, Helvetica, sans-serif;
    }

    & .sidebar-title-multiline {
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: flex-start;
      height: auto;
      flex-shrink: 0;

      & .sidebar-title-line {
        color: v-bind(getLogoTextColor);
        font-weight: 700;
        font-size: 14px;
        line-height: 20px;
        font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", "PingFang SC", "Hiragino Sans GB", "Microsoft YaHei", "Helvetica Neue", Helvetica, Arial, sans-serif;
        white-space: nowrap;
        display: block;
        letter-spacing: 1px;

        &:nth-child(2) {
          font-size: 13px;
          font-weight: 500;
        }
      }
    }
  }

  &.collapse {
    .sidebar-logo-link {
      justify-content: center;
      padding-left: 0;
    }
    .sidebar-logo {
      margin-right: 0;
    }
  }
}
</style>