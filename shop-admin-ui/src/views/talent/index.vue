<template>
  <div class="app-container">
    <div class="page-header">
      <h1 class="page-title">达人管理</h1>
      <p class="page-subtitle">管理达人信息、选品及带货订单</p>
    </div>

    <el-tabs v-model="activeTab" type="border-card" class="talent-tabs">
      <!-- Tab 1: 达人管理 -->
      <el-tab-pane label="达人管理" name="talent">
        <TalentList ref="talentRef" />
      </el-tab-pane>

      <!-- Tab 2: 选品管理 -->
      <el-tab-pane label="选品管理" name="product">
        <TalentProduct ref="productRef" />
      </el-tab-pane>

      <!-- Tab 3: 订单管理 -->
      <el-tab-pane label="订单管理" name="order">
        <TalentOrder ref="orderRef" />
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
.page-header {
  margin-bottom: 20px;

  .page-title {
    font-size: 20px;
    font-weight: 500;
    margin: 0 0 8px 0;
    color: #303133;
  }

  .page-subtitle {
    font-size: 14px;
    color: #909399;
    margin: 0;
  }
}

.talent-tabs {
  ::v-deep .el-tabs__header {
    margin-bottom: 0;
  }

  ::v-deep .el-tabs__content {
    padding: 20px;
    background: #fff;
    border: 1px solid #dcdfe6;
    border-top: none;
  }
}
</style>
