# 标题栏和WebView优化计划

## 需求概述
1. 标题栏改为深色系，标题栏文字改为浅色系
2. 优化WebView显示，解决移动端响应式网站显示不全的问题

## 详细实施步骤

### 步骤1：修改首页标题栏样式
- 修改 `activity_home.xml`
- 标题栏背景改为深色系（如深蓝色 #1565C0）
- 标题栏文字改为浅色系（如白色 #FFFFFF）

### 步骤2：修改主页面标题栏样式
- 修改 `activity_main.xml`
- 标题栏背景改为深色系
- 标题栏文字改为浅色系

### 步骤3：优化WebView配置
- 修改 `MainActivity.kt`
- 设置WebView使用视口元标签
- 设置WebView的默认视口宽度
- 启用自适应屏幕
- 设置loadWithOverviewMode和useWideViewPort

## 文件变更清单

| 文件路径 | 操作 |
|---------|------|
| `app/src/main/res/layout/activity_home.xml` | 修改 |
| `app/src/main/res/layout/activity_main.xml` | 修改 |
| `app/src/main/java/cn/serena/moyuclub/MainActivity.kt` | 修改 |

## WebView优化方案
```kotlin
// 关键配置
webSettings.useWideViewPort = true  // 使用宽视口
webSettings.loadWithOverviewMode = true  // 按overview模式加载
webSettings.layoutAlgorithm = WebSettings.LayoutAlgorithm.NORMAL  // 使用正常布局算法
```
