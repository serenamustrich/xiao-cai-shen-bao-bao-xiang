# 小财神百宝箱 - 启动页与顶部标题栏开发计划

## 需求概述
1. 增加启动页（Splash Screen），为后续开屏广告做准备
2. 启动页显示文字"小财神百宝箱，开启一天好心情"
3. 启动页显示2秒后自动跳转到主页面
4. 主页面顶部增加10%高度的标题栏显示App名称，WebView相应缩小

## 详细实施步骤

### 步骤1：创建启动页布局文件
- 创建 `app/src/main/res/layout/activity_splash.xml`
- 使用 ConstraintLayout 作为根布局
- 添加TextView显示文字"小财神百宝箱，开启一天好心情"
- 设置文字居中显示，字体大小和颜色

### 步骤2：创建启动页Activity
- 创建 `app/src/main/java/cn/serena/moyuclub/SplashActivity.kt`
- 使用Handler延迟2秒（2000毫秒）
- 2秒后跳转到MainActivity并finish当前Activity

### 步骤3：修改AndroidManifest.xml
- 将SplashActivity设为启动Activity（LAUNCHER）
- 将MainActivity改为普通Activity

### 步骤4：修改主页面布局
- 修改 `app/src/main/res/layout/activity_main.xml`
- 在顶部添加标题栏（高度为父布局的10%）
- 标题栏显示"小财神百宝箱"
- WebView高度调整为90%，放置在标题栏下方

### 步骤5：确保MainActivity网络权限正常
- 确认AndroidManifest.xml中已有网络权限

## 文件变更清单

| 文件路径 | 操作 |
|---------|------|
| `app/src/main/res/layout/activity_splash.xml` | 新建 |
| `app/src/main/java/cn/serena/moyuclub/SplashActivity.kt` | 新建 |
| `app/src/main/AndroidManifest.xml` | 修改 |
| `app/src/main/res/layout/activity_main.xml` | 修改 |

## 技术要点
- 使用Handler实现2秒延迟跳转
- 使用ConstraintLayout的百分比布局控制高度
- 启动页先实现文字显示，为后续广告SDK预留接口
