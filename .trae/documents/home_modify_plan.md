# 首页修改计划

## 需求概述
1. 首页标题栏文字移动到下方5%高度的居中位置（与MainActivity一致）
2. 小游戏和小工具入口卡片不显示域名
3. 首页标题栏文字永远显示"小财神百宝箱"
4. 首页标题栏要避开状态栏（挖孔屏适配）

## 详细实施步骤

### 步骤1：修改首页布局文件
- 修改 `app/src/main/res/layout/activity_home.xml`
- 调整标题栏内部布局结构，添加顶部占位View
- 将文字移动到下方5%高度的居中位置
- 移除入口卡片的描述文字（域名）

### 步骤2：修改HomeActivity
- 修改 `app/src/main/java/cn/serena/moyuclub/HomeActivity.kt`
- 适配挖孔屏，添加标题栏顶部占位View的高度调整逻辑

### 步骤3：修改strings.xml
- 移除不需要的入口描述文字

## 文件变更清单

| 文件路径 | 操作 |
|---------|------|
| `app/src/main/res/layout/activity_home.xml` | 修改 |
| `app/src/main/java/cn/serena/moyuclub/HomeActivity.kt` | 修改 |
| `app/src/main/res/values/strings.xml` | 修改 |

## 布局调整说明
- 标题栏总高度：10%（parent的10%）
- 新增顶部占位View：动态高度，用于避开状态栏/挖孔区域
- 文字区域：5%高度，垂直居中于下半部分
- 底部装饰线：2dp高度
