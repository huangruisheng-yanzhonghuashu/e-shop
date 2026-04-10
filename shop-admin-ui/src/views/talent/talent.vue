<template>
  <div class="talent-container">
    <!-- 搜索栏 -->
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="达人昵称" prop="talentName">
        <el-input v-model="queryParams.talentName" placeholder="请输入达人昵称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="平台类型" prop="platformType">
        <el-select v-model="queryParams.platformType" placeholder="请选择平台类型" clearable>
          <el-option label="抖音" value="douyin" />
          <el-option label="快手" value="kuaishou" />
          <el-option label="小红书" value="xiaohongshu" />
        </el-select>
      </el-form-item>
      <el-form-item label="账号名称" prop="accountName">
        <el-input v-model="queryParams.accountName" placeholder="请输入账号名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="达人等级" prop="level">
        <el-select v-model="queryParams.level" placeholder="请选择达人等级" clearable>
          <el-option label="普通" value="normal" />
          <el-option label="优质" value="vip" />
          <el-option label="顶级" value="svip" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="正常" value="0" />
          <el-option label="停用" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮栏 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['talent:list:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['talent:list:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['talent:list:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['talent:list:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 数据表格 -->
    <el-table v-loading="loading" :data="talentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="达人ID" align="center" prop="talentId" width="80" />
      <el-table-column label="达人昵称" align="center" prop="talentName" :show-overflow-tooltip="true" />
      <el-table-column label="平台类型" align="center" prop="platformType" width="100">
        <template slot-scope="scope">
          <el-tag size="small" :type="scope.row.platformType === 'douyin' ? 'primary' : scope.row.platformType === 'kuaishou' ? 'success' : 'danger'">
            {{ scope.row.platformType === 'douyin' ? '抖音' : scope.row.platformType === 'kuaishou' ? '快手' : scope.row.platformType === 'xiaohongshu' ? '小红书' : scope.row.platformType }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="账号名称" align="center" prop="accountName" :show-overflow-tooltip="true" />
      <el-table-column label="粉丝数量" align="center" prop="fansCount" width="100">
        <template slot-scope="scope">
          <span>{{ formatFansCount(scope.row.fansCount) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="达人等级" align="center" prop="level" width="100">
        <template slot-scope="scope">
          <el-tag :type="scope.row.level === 'svip' ? 'danger' : scope.row.level === 'vip' ? 'warning' : 'info'">
            {{ scope.row.level === 'normal' ? '普通' : scope.row.level === 'vip' ? '优质' : scope.row.level === 'svip' ? '顶级' : scope.row.level }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="默认佣金" align="center" prop="commissionRate" width="100">
        <template slot-scope="scope">
          <span>{{ scope.row.commissionRate }}%</span>
        </template>
      </el-table-column>
      <el-table-column label="联系人" align="center" prop="contactName" width="100" />
      <el-table-column label="联系电话" align="center" prop="contactPhone" width="120" />
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <el-switch v-model="scope.row.status" active-value="0" inactive-value="1" @change="handleStatusChange(scope.row)" />
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['talent:list:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['talent:list:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <!-- 添加或修改达人信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="700px" append-to-body>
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
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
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
