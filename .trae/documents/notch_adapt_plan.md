# 小财神百宝箱 - 挖孔屏适配计划

## 需求概述
1. 增加挖孔屏（刘海屏/水滴屏）适配
2. 第一次启动应用时识别设备是否有挖孔屏
3. 如果有挖孔屏，标题栏文字下移避开挖孔区域
4. 标题栏的高度和底色区域保持不变

## 详细实施步骤

### 步骤1：创建挖孔屏识别工具类
- 创建 `app/src/main/java/cn/serena/moyuclub/utils/NotchUtil.kt`
- 封装判断设备是否有挖孔屏的方法
- 封装获取挖孔区域高度的方法
- 使用Android P及以上系统的官方API：`WindowInsets.Type.displayCutout()`

### 步骤2：创建安全区域管理类
- 创建 `app/src/main/java/cn/serena/moyuclub/utils/SafeAreaUtil.kt`
- 提供获取顶部安全区域（状态栏+挖孔区域）高度的方法
- 提供获取底部安全区域高度的方法

### 步骤3：修改SplashActivity
- 在启动页检测挖孔屏信息
- 记录挖孔区域高度，用于后续页面使用

### 步骤4：修改MainActivity
- 检测设备挖孔区域
- 动态调整标题栏文字的paddingTop，避开挖孔区域
- 标题栏容器高度保持不变

### 步骤5：修改主页面布局
- 修改 `activity_main.xml`
- 给标题栏文字增加id，方便代码中动态调整位置

## 文件变更清单

| 文件路径 | 操作 |
|---------|------|
| `app/src/main/java/cn/serena/moyuclub/utils/NotchUtil.kt` | 新建 |
| `app/src/main/java/cn/serena/moyuclub/utils/SafeAreaUtil.kt` | 新建 |
| `app/src/main/java/cn/serena/moyuclub/SplashActivity.kt` | 修改 |
| `app/src/main/java/cn/serena/moyuclub/MainActivity.kt` | 修改 |
| `app/src/main/res/layout/activity_main.xml` | 修改 |

## 技术方案

### 挖孔屏识别方案
```kotlin
// Android P及以上使用官方API
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
    val displayCutout = window.decorView.rootWindowInsets.displayCutout
    if (displayCutout != null) {
        // 获取挖孔区域的安全边距
        val safeInsetTop = displayCutout.safeInsetTop
    }
}
```

### 标题栏适配方案
- 标题栏容器高度保持10%不变
- 只调整文字的paddingTop来避开挖孔区域
- 文字使用`android:layout_marginTop`或设置padding来实现下移
