# Material Icons 参考

## 当前使用的图标

在 `MainActivity.kt` 中，底部导航栏使用以下图标：

```kotlin
val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, Icons.Default.Home, "首页"),
    BottomNavItem(Screen.Calculator, Icons.Default.Build, "计算器"),
    BottomNavItem(Screen.Budget, Icons.Default.List, "预算"),
    BottomNavItem(Screen.Profile, Icons.Default.Person, "我的")
)
```

## 常用的 Material Icons.Default 图标

以下是 Material Icons 中确定存在的常用图标：

### 导航相关
- `Icons.Default.Home` - 首页
- `Icons.Default.Menu` - 菜单
- `Icons.Default.ArrowBack` - 返回
- `Icons.Default.ArrowForward` - 前进
- `Icons.Default.Close` - 关闭

### 操作相关
- `Icons.Default.Add` - 添加
- `Icons.Default.Delete` - 删除
- `Icons.Default.Edit` - 编辑
- `Icons.Default.Done` - 完成
- `Icons.Default.Check` - 勾选
- `Icons.Default.Clear` - 清除
- `Icons.Default.Refresh` - 刷新
- `Icons.Default.Search` - 搜索
- `Icons.Default.Settings` - 设置

### 内容相关
- `Icons.Default.List` - 列表
- `Icons.Default.Info` - 信息
- `Icons.Default.Star` - 星标
- `Icons.Default.Favorite` - 收藏
- `Icons.Default.Share` - 分享
- `Icons.Default.Email` - 邮件
- `Icons.Default.Phone` - 电话
- `Icons.Default.Place` - 位置

### 用户相关
- `Icons.Default.Person` - 个人
- `Icons.Default.AccountCircle` - 账户
- `Icons.Default.Face` - 头像

### 工具相关
- `Icons.Default.Build` - 工具/构建
- `Icons.Default.Create` - 创建
- `Icons.Default.DateRange` - 日期范围
- `Icons.Default.Lock` - 锁定
- `Icons.Default.Notifications` - 通知

### 媒体相关
- `Icons.Default.PlayArrow` - 播放
- `Icons.Default.Pause` - 暂停
- `Icons.Default.Stop` - 停止

### 文件相关
- `Icons.Default.Folder` - 文件夹
- `Icons.Default.AttachFile` - 附件
- `Icons.Default.CloudUpload` - 上传
- `Icons.Default.CloudDownload` - 下载

## 如果需要更多图标

### 方法 1: 使用 Material Icons Extended

在 `app/build.gradle.kts` 中添加：

```kotlin
implementation("androidx.compose.material:material-icons-extended:1.6.0")
```

然后可以使用更多图标，例如：
- `Icons.Filled.Calculate` - 计算器
- `Icons.Filled.AccountBalance` - 账户余额
- `Icons.Filled.Construction` - 施工
- `Icons.Filled.ShoppingCart` - 购物车

### 方法 2: 使用自定义图标

创建自定义 SVG 图标并转换为 ImageVector。

## 推荐的图标替换方案

如果你想要更合适的图标，可以考虑：

### 计算器
- `Icons.Default.Build` (当前使用)
- 或添加 Extended 库后使用 `Icons.Filled.Calculate`

### 预算
- `Icons.Default.List` (当前使用)
- `Icons.Default.AttachMoney` (如果存在)
- 或添加 Extended 库后使用 `Icons.Filled.AccountBalance`

### 施工进度
- `Icons.Default.Build`
- 或添加 Extended 库后使用 `Icons.Filled.Construction`

### 材料清单
- `Icons.Default.List`
- `Icons.Default.Folder`
- 或添加 Extended 库后使用 `Icons.Filled.Inventory`

## 注意事项

1. **Icons.Default** 包含的图标有限，但不需要额外依赖
2. **Icons.Filled/Outlined/Rounded** 需要添加 `material-icons-extended` 依赖
3. Extended 库会增加约 1-2MB 的 APK 大小
4. 建议先使用 Default 图标，后续需要时再添加 Extended 库

## 当前项目状态

✅ 已修复图标问题，使用以下确定存在的图标：
- 首页: `Icons.Default.Home`
- 计算器: `Icons.Default.Build`
- 预算: `Icons.Default.List`
- 我的: `Icons.Default.Person`

这些图标都是 Material Icons 的核心图标，无需额外依赖。
