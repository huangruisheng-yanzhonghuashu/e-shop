<template>
  <div class="app-container">
    <!-- 筛选条件 -->
    <el-card class="filter-card">
      <template #header>
        <div class="card-header">
          <el-icon><Filter /></el-icon>
          <span>筛选条件</span>
        </div>
      </template>
      <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="100px">
        <el-form-item label="达人昵称" prop="talentName">
          <el-input v-model="queryParams.talentName" placeholder="请输入达人昵称" clearable style="width: 180px" @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="平台类型" prop="platformType">
          <el-select v-model="queryParams.platformType" placeholder="请选择平台类型" clearable style="width: 130px">
            <el-option label="抖音" value="douyin" />
            <el-option label="快手" value="kuaishou" />
            <el-option label="小红书" value="xiaohongshu" />
          </el-select>
        </el-form-item>
        <el-form-item label="达人等级" prop="level">
          <el-select v-model="queryParams.level" placeholder="请选择达人等级" clearable style="width: 130px">
            <el-option label="普通" value="normal" />
            <el-option label="优质" value="vip" />
            <el-option label="顶级" value="svip" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 130px">
            <el-option label="正常" value="0" />
            <el-option label="停用" value="1" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Search" @click="handleQuery">筛选</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 达人列表 -->
    <el-card class="list-card">
      <template #header>
        <div class="card-header">
          <span>达人列表</span>
        </div>
      </template>

      <!-- 操作按钮栏 -->
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['talent:list:add']">新增</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate" v-hasPermi="['talent:list:edit']">修改</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete" v-hasPermi="['talent:list:remove']">删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['talent:list:export']">导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <!-- 数据表格 -->
      <el-table v-loading="loading" :data="talentList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="达人ID" align="center" prop="talentId" width="80" />
        <el-table-column label="达人昵称" align="center" prop="talentName" :show-overflow-tooltip="true" />
        <el-table-column label="平台类型" align="center" prop="platformType" width="100">
          <template #default="{ row }">
            <el-tag size="small" :type="row.platformType === 'douyin' ? 'primary' : row.platformType === 'kuaishou' ? 'success' : 'danger'">
              {{ row.platformType === 'douyin' ? '抖音' : row.platformType === 'kuaishou' ? '快手' : row.platformType === 'xiaohongshu' ? '小红书' : row.platformType }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="账号名称" align="center" prop="accountName" :show-overflow-tooltip="true" />
        <el-table-column label="粉丝数量" align="center" prop="fansCount" width="100">
          <template #default="{ row }">
            <span>{{ formatFansCount(row.fansCount) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="达人等级" align="center" prop="level" width="100">
          <template #default="{ row }">
            <el-tag :type="row.level === 'svip' ? 'danger' : row.level === 'vip' ? 'warning' : 'info'">
              {{ row.level === 'normal' ? '普通' : row.level === 'vip' ? '优质' : row.level === 'svip' ? '顶级' : row.level }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="默认佣金" align="center" prop="commissionRate" width="100">
          <template #default="{ row }">
            <span>{{ row.commissionRate }}%</span>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" prop="status" width="80">
          <template #default="{ row }">
            <el-switch v-model="row.status" active-value="0" inactive-value="1" @change="handleStatusChange(row)" />
          </template>
        </el-table-column>
        <el-table-column label="创建时间" align="center" prop="createTime" width="150">
          <template #default="{ row }">
            <span>{{ parseTime(row.createTime) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
          <template #default="{ row }">
            <el-button link type="primary" icon="Edit" @click="handleUpdate(row)" v-hasPermi="['talent:list:edit']">修改</el-button>
            <el-button link type="primary" icon="Delete" @click="handleDelete(row)" v-hasPermi="['talent:list:remove']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <!-- 添加或修改达人信息对话框 -->
    <el-dialog :title="title" v-model="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="达人昵称" prop="talentName">
              <el-input v-model="form.talentName" placeholder="请输入达人昵称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="平台类型" prop="platformType">
              <el-select v-model="form.platformType" placeholder="请选择平台类型" style="width: 100%">
                <el-option label="抖音" value="douyin" />
                <el-option label="快手" value="kuaishou" />
                <el-option label="小红书" value="xiaohongshu" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="平台账号" prop="platformAccount">
              <el-input v-model="form.platformAccount" placeholder="请输入平台账号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="账号名称" prop="accountName">
              <el-input v-model="form.accountName" placeholder="请输入账号名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="粉丝数量" prop="fansCount">
              <el-input-number v-model="form.fansCount" :min="0" placeholder="请输入粉丝数量" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="达人等级" prop="level">
              <el-select v-model="form.level" placeholder="请选择达人等级" style="width: 100%">
                <el-option label="普通" value="normal" />
                <el-option label="优质" value="vip" />
                <el-option label="顶级" value="svip" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="默认佣金(%)" prop="commissionRate">
              <el-input-number v-model="form.commissionRate" :min="0" :max="100" :precision="2" placeholder="请输入默认佣金比例" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">停用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="联系人" prop="contactName">
              <el-input v-model="form.contactName" placeholder="请输入联系人姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="contactPhone">
              <el-input v-model="form.contactPhone" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="联系微信" prop="contactWechat">
              <el-input v-model="form.contactWechat" placeholder="请输入联系微信" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注内容" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { listTalent, getTalent, addTalent, updateTalent, delTalent, exportTalent } from '@/api/talent/talent'

export default {
  name: 'TalentList',
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 达人信息表格数据
      talentList: [],
      // 弹出层标题
      title: '',
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        talentName: undefined,
        platformType: undefined,
        accountName: undefined,
        level: undefined,
        status: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        talentName: [{ required: true, message: '达人昵称不能为空', trigger: 'blur' }],
        platformType: [{ required: true, message: '平台类型不能为空', trigger: 'change' }],
        platformAccount: [{ required: true, message: '平台账号不能为空', trigger: 'blur' }],
        level: [{ required: true, message: '达人等级不能为空', trigger: 'change' }],
        status: [{ required: true, message: '状态不能为空', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询达人信息列表 */
    getList() {
      this.loading = true
      listTalent(this.queryParams).then(response => {
        this.talentList = response.data
        this.total = response.total
        this.loading = false
      })
    },
    /** 格式化粉丝数量 */
    formatFansCount(count) {
      if (!count) return '0'
      if (count >= 10000) {
        return (count / 10000).toFixed(1) + '万'
      }
      return count
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.talentId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 状态修改 */
    handleStatusChange(row) {
      const text = row.status === '0' ? '启用' : '停用'
      this.$modal.confirm('确认要"' + text + '""' + row.talentName + '"达人吗？').then(function () {
        return updateTalent(row)
      }).then(() => {
        this.$modal.msgSuccess(text + '成功')
      }).catch(function () {
        row.status = row.status === '0' ? '1' : '0'
      })
    },
    /** 取消按钮 */
    cancel() {
      this.open = false
      this.reset()
    },
    /** 表单重置 */
    reset() {
      this.form = {
        talentId: undefined,
        talentName: undefined,
        platformType: undefined,
        platformAccount: undefined,
        accountName: undefined,
        fansCount: 0,
        level: 'normal',
        commissionRate: 0,
        contactName: undefined,
        contactPhone: undefined,
        contactWechat: undefined,
        status: '0',
        remark: undefined
      }
      this.resetForm('form')
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加达人信息'
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const talentId = row.talentId || this.ids
      getTalent(talentId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改达人信息'
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (valid) {
          if (this.form.talentId != null) {
            updateTalent(this.form).then(response => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addTalent(this.form).then(response => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const talentIds = row.talentId || this.ids
      this.$modal.confirm('是否确认删除达人信息编号为"' + talentIds + '"的数据项？').then(function () {
        return delTalent(talentIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('/talent/list/export', {
        ...this.queryParams
      }, `talent_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style lang="scss" scoped>
.app-container {
  .filter-card {
    margin-bottom: 20px;
  }

  .card-header {
    display: flex;
    align-items: center;
    font-weight: 600;

    .el-icon {
      margin-right: 8px;
      font-size: 16px;
    }
  }

  .text-muted {
    color: #909399;
  }
}
</style>
