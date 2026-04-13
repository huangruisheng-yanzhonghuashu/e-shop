<template>
  <div class="app-container">
    <el-tabs v-model="activeTab" type="border-card" class="talent-tabs">
      <!-- Tab 1: 达人管理 -->
      <el-tab-pane label="达人管理" name="talent">
        <keep-alive>
          <TalentList ref="talentRef" />
        </keep-alive>
      </el-tab-pane>

      <!-- Tab 2: 选品管理 -->
      <el-tab-pane label="选品管理" name="product">
        <keep-alive>
          <TalentProduct ref="productRef" />
        </keep-alive>
      </el-tab-pane>

      <!-- Tab 3: 订单管理 -->
      <el-tab-pane label="订单管理" name="order">
        <keep-alive>
          <TalentOrder ref="orderRef" />
        </keep-alive>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script>
import TalentList from './talent.vue'
import TalentProduct from './product.vue'
import TalentOrder from './order.vue'

export default {
  name: 'TalentIndex',
  components: {
    TalentList,
    TalentProduct,
    TalentOrder
  },
  data() {
    return {
      activeTab: 'talent'
    }
  },
  watch: {
    activeTab(val) {
      // 切换Tab时刷新数据
      this.$nextTick(() => {
        if (val === 'talent' && this.$refs.talentRef) {
          this.$refs.talentRef.getList()
        } else if (val === 'product' && this.$refs.productRef) {
          this.$refs.productRef.getList()
        } else if (val === 'order' && this.$refs.orderRef) {
          this.$refs.orderRef.getList()
        }
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.talent-tabs {
  :deep(.el-tabs__header) {
    margin-bottom: 0;
  }

  :deep(.el-tabs__content) {
    padding: 20px;
    background: #fff;
    border: 1px solid #dcdfe6;
    border-top: none;
  }
}
</style>
