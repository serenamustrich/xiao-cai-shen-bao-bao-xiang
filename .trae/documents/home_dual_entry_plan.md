# 首页双入口开发计划

## 需求概述
1. 在App首页创建2个入口
2. 入口1: www.richccy.com → 叫做"小游戏"
3. 入口2: tools.richccy.com → 叫做"小工具"

## 详细实施步骤

### 步骤1：创建首页布局文件
- 创建 `app/src/main/res/layout/activity_home.xml`
- 使用ConstraintLayout布局
- 顶部显示App名称标题
- 中间显示2个入口按钮（小游戏、小工具）
- 按钮使用卡片样式，带图标和文字

### 步骤2：创建首页Activity
- 创建 `app/src/main/java/cn/serena/moyuclub/HomeActivity.kt`
- 处理2个按钮的点击事件
- 点击后跳转到MainActivity，并传递URL参数

### 步骤3：修改MainActivity
- 修改MainActivity支持接收URL参数
- 根据传入的URL加载对应的网页

### 步骤4：修改SplashActivity
- 修改跳转逻辑，从跳转到MainActivity改为跳转到HomeActivity

### 步骤5：修改AndroidManifest.xml
- 注册HomeActivity
- 将HomeActivity设为启动Activity

## 文件变更清单

| 文件路径 | 操作 |
|---------|------|
| `app/src/main/res/layout/activity_home.xml` | 新建 |
| `app/src/main/java/cn/serena/moyuclub/HomeActivity.kt` | 新建 |
| `app/src/main/java/cn/serena/moyuclub/MainActivity.kt` | 修改 |
| `app/src/main/java/cn/serena/moyuclub/SplashActivity.kt` | 修改 |
| `app/src/main/AndroidManifest.xml` | 修改 |

## 技术方案

### 首页布局
- 顶部标题栏（显示"小财神百宝箱"）
- 2个卡片按钮，均分垂直空间
- 每个按钮包含：图标 + 文字描述

### Activity跳转
- 使用Intent传递URL参数
- MainActivity通过getIntent获取URL并加载
