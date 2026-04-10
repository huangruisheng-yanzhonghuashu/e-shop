# Design System: Shop - 电商自动化运营平台 (Supabase 风格)

## 1. Visual Theme & Atmosphere

### 设计哲学
- **代码优先**: 开发者工具属性，深色主题营造专业编程氛围
- **深翠绿品牌**: 使用 Supabase 标志性的深翠绿作为主色调
- **高对比度**: 深色背景配亮色文字，确保代码和数据的可读性
- **现代极简**: 简洁的界面元素，聚焦内容本身

### 视觉氛围
- 深色主题为主，营造沉浸式开发体验
- 深翠绿 (#3ECF8E) 作为品牌强调色
- 卡片式布局，层次分明
- 代码风格的等宽字体用于数据展示

### 密度与留白
- 中等密度，适合数据密集型界面
- 卡片间距 24px，内边距 24px
- 表单元素间距 16px

---

## 2. Color Palette & Roles

### 主色调 (深翠绿)
| 名称 | 色值 | 用途 |
|------|------|------|
| Brand | `#3ECF8E` | 主按钮、品牌标识、关键操作 |
| Brand Hover | `#3DD68C` | 按钮悬停状态 |
| Brand Light | `#3ECF8E20` | 选中背景、hover 背景 |
| Brand Dark | `#2EBF7E` | 按下状态 |

### 背景色 (深色主题)
| 名称 | 色值 | 用途 |
|------|------|------|
| BG Primary | `#1C1C1C` | 主背景色 |
| BG Secondary | `#232323` | 卡片背景、次级背景 |
| BG Tertiary | `#2E2E2E` | 输入框背景、hover 背景 |
| BG Elevated | `#282828` | 悬浮卡片、弹窗背景 |

### 文字颜色
| 名称 | 色值 | 用途 |
|------|------|------|
| Text Primary | `#FFFFFF` | 主标题、重要文字 |
| Text Secondary | `#B4B4B4` | 正文、描述 |
| Text Tertiary | `#6B6B6B` | 占位符、禁用文字 |
| Text Brand | `#3ECF8E` | 品牌文字、链接 |

### 功能色
| 名称 | 色值 | 用途 |
|------|------|------|
| Success | `#3ECF8E` | 成功状态（与品牌色一致） |
| Warning | `#F59E0B` | 警告、提示 |
| Error | `#FF6B6B` | 错误、危险操作 |
| Info | `#64B5F6` | 信息提示 |

### 边框与分隔
| 名称 | 色值 | 用途 |
|------|------|------|
| Border Default | `#3E3E3E` | 默认边框 |
| Border Hover | `#4E4E4E` | 悬停边框 |
| Border Focus | `#3ECF8E` | 聚焦边框 |
| Divider | `#2E2E2E` | 分隔线 |

---

## 3. Typography Rules

### 字体栈
```css
/* 主字体 */
font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;

/* 代码/数据字体 */
font-family: 'JetBrains Mono', 'Fira Code', 'Monaco', monospace;
```

### 字号层级
| 级别 | 大小 | 字重 | 行高 | 用途 |
|------|------|------|------|------|
| H1 | 32px | 700 | 1.2 | 页面大标题 |
| H2 | 24px | 600 | 1.3 | 区块标题 |
| H3 | 20px | 600 | 1.4 | 卡片标题 |
| H4 | 16px | 600 | 1.5 | 小标题 |
| Body | 14px | 400 | 1.6 | 正文 |
| Small | 13px | 400 | 1.5 | 辅助文字 |
| Caption | 12px | 400 | 1.5 | 标签、说明 |
| Code | 13px | 400 | 1.5 | 代码、数据 |

### 文字颜色规范
- 主标题: `Text Primary` (#FFFFFF)
- 正文: `Text Secondary` (#B4B4B4)
- 次要/提示: `Text Tertiary` (#6B6B6B)
- 链接: `Brand` (#3ECF8E)
- 禁用: `Text Tertiary` (#6B6B6B)

---

## 4. Component Stylings

### 按钮

#### 主按钮 (Primary - Brand)
```css
background: #3ECF8E;
color: #1C1C1C;
border-radius: 6px;
padding: 10px 20px;
font-size: 14px;
font-weight: 600;
border: none;
transition: all 0.2s;
/* Hover */
background: #3DD68C;
transform: translateY(-1px);
box-shadow: 0 4px 12px rgba(62, 207, 142, 0.3);
/* Active */
background: #2EBF7E;
transform: translateY(0);
```

#### 次要按钮 (Secondary)
```css
background: transparent;
color: #FFFFFF;
border: 1px solid #3E3E3E;
border-radius: 6px;
/* Hover */
border-color: #3ECF8E;
color: #3ECF8E;
background: rgba(62, 207, 142, 0.1);
```

#### 幽灵按钮 (Ghost)
```css
background: transparent;
color: #B4B4B4;
border: none;
/* Hover */
color: #FFFFFF;
background: rgba(255, 255, 255, 0.05);
```

### 输入框

#### 标准输入框 (深色主题)
```css
height: 44px;
padding: 0 16px;
border: 1px solid #3E3E3E;
border-radius: 6px;
font-size: 14px;
background: #2E2E2E;
color: #FFFFFF;
transition: all 0.2s;
/* Hover */
border-color: #4E4E4E;
/* Focus */
border-color: #3ECF8E;
box-shadow: 0 0 0 3px rgba(62, 207, 142, 0.15);
/* Placeholder */
color: #6B6B6B;
/* Error */
border-color: #FF6B6B;
box-shadow: 0 0 0 3px rgba(255, 107, 107, 0.15);
```

#### 输入框图标
- 左内边距: 44px (给图标留空间)
- 图标颜色: `#6B6B6B`
- 图标大小: 18px
- Focus 时图标颜色: `#3ECF8E`

### 卡片

#### 标准卡片
```css
background: #232323;
border-radius: 8px;
padding: 24px;
border: 1px solid #2E2E2E;
transition: all 0.2s;
/* Hover */
border-color: #3E3E3E;
background: #282828;
```

#### 悬浮卡片
```css
/* 在标准卡片基础上 */
box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3);
```

### 登录表单专用样式 (Supabase 风格)

#### 登录卡片
```css
background: #232323;
border-radius: 12px;
padding: 48px;
width: 420px;
border: 1px solid #2E2E2E;
box-shadow: 0 25px 80px rgba(0, 0, 0, 0.5);
```

#### 登录页背景
```css
background: #1C1C1C;
/* 可选：添加微妙的渐变 */
background: linear-gradient(180deg, #1C1C1C 0%, #161616 100%);
```

#### 品牌 Logo 区域
```css
/* Logo 背景 */
background: #3ECF8E;
border-radius: 12px;
width: 64px;
height: 64px;
/* Logo 图标 */
color: #1C1C1C;
font-size: 32px;
```

---

## 5. Layout Principles

### 间距系统
| Token | 值 | 用途 |
|-------|-----|------|
| space-xs | 4px | 图标与文字间距 |
| space-sm | 8px | 紧凑元素间距 |
| space-md | 16px | 表单元素间距 |
| space-lg | 24px | 卡片内边距 |
| space-xl | 32px | 区块间距 |
| space-2xl | 48px | 大区块间距 |

### 布局结构
- 侧边栏宽度: 240px (固定)
- 顶部导航高度: 64px
- 内容区最大宽度: 1440px
- 内容区水平内边距: 32px

### 网格系统
- 使用 24 栅格系统
- 常用列数: 2列(12+12)、3列(8+8+8)、4列(6+6+6+6)
- 列间距: 24px

---

## 6. Depth & Elevation

### 阴影层级 (深色主题)
| 层级 | 阴影值 | 用途 |
|------|--------|------|
| Shadow SM | `0 1px 2px rgba(0,0,0,0.3)` | 卡片默认 |
| Shadow MD | `0 4px 12px rgba(0,0,0,0.4)` | 悬浮卡片 |
| Shadow LG | `0 8px 30px rgba(0,0,0,0.5)` | 下拉菜单、弹窗 |
| Shadow XL | `0 25px 80px rgba(0,0,0,0.6)` | 登录卡片、模态框 |

### 层级顺序 (Z-Index)
| 元素 | Z-Index |
|------|---------|
| 基础内容 | 1 |
| 悬浮元素 | 10 |
| 下拉菜单 | 100 |
| 侧边栏 | 200 |
| 顶部导航 | 300 |
| 模态框遮罩 | 1000 |
| 模态框内容 | 1001 |
| Toast 提示 | 2000 |

---

## 7. Do's and Don'ts

### ✅ Do
- 使用深色主题作为主界面
- 深翠绿 (#3ECF8E) 用于主要操作和品牌标识
- 保持高对比度，确保可读性
- 使用等宽字体展示代码和数据
- 卡片使用微妙的边框而非阴影
- 保持圆角一致性（6px 或 8px）

### ❌ Don't
- 不要在深色背景上使用纯白色文字（使用 #B4B4B4）
- 避免使用过多的颜色，保持单色为主
- 不要使用浅色主题组件混入深色界面
- 避免阴影过重，深色主题使用边框区分层次
- 不要忽略焦点状态的可视性

---

## 8. Responsive Behavior

### 断点设置
| 断点 | 宽度 | 行为 |
|------|------|------|
| Mobile | < 768px | 侧边栏收起，单列布局 |
| Tablet | 768px - 1024px | 侧边栏可收起，2列布局 |
| Desktop | > 1024px | 完整布局 |

### 登录页响应式
- **Desktop**: 登录卡片居中，最大宽度 420px
- **Tablet**: 登录卡片居中，保持样式
- **Mobile**: 登录卡片宽度 100%，无边距

### 触摸目标
- 最小点击区域: 44px × 44px
- 按钮高度: 44px
- 表单元素间距: 16px

---

## 9. Agent Prompt Guide

### 快速颜色参考
```
品牌色: #3ECF8E (深翠绿)
成功: #3ECF8E (深翠绿)
警告: #F59E0B (橙色)
错误: #FF6B6B (红色)
信息: #64B5F6 (蓝色)
主背景: #1C1C1C (近黑)
卡片背景: #232323 (深灰)
输入框背景: #2E2E2E (中深灰)
主文字: #FFFFFF (白色)
次要文字: #B4B4B4 (浅灰)
占位符: #6B6B6B (中灰)
边框: #3E3E3E (灰色)
```

### 登录页设计提示词 (Supabase 风格)
> 创建一个 Supabase 风格的深色主题登录页面：
> - 背景色 #1C1C1C，卡片背景 #232323
> - 深翠绿 (#3ECF8E) Logo 和主按钮
> - 中央登录卡片，圆角 12px，边框 #2E2E2E
> - 输入框深色背景 #2E2E2E，聚焦时深翠绿边框
> - 白色主标题，灰色次要文字
> - 整体风格：开发者工具、代码优先、专业深色

### 组件开发提示词
> 基于 Supabase DESIGN.md 规范，创建一个数据卡片组件：
> - 背景 #232323，圆角 8px，边框 #2E2E2E
> - 深翠绿指标线或标签
> - 白色数值，灰色描述文字
> - 悬停时边框变为 #3E3E3E
> - 使用 Inter 字体家族

### 关键设计原则
1. **深色优先**: 所有界面默认深色主题
2. **深翠绿品牌**: 所有主要操作使用 #3ECF8E
3. **高对比度**: 确保文字在深色背景上清晰可读
4. **代码风格**: 数据展示使用等宽字体
5. **微妙边框**: 使用边框而非阴影区分层次
