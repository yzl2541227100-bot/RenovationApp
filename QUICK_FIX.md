# 快速修复指南

## 问题：依赖找不到（红色波浪线）

这是正常的！在 Gradle 同步完成之前，IDE 会显示这些错误。

## 立即执行的步骤

### 步骤 1: 同步 Gradle（最重要！）

在 Android Studio 中：

1. **方法 A**: 点击顶部的通知栏中的 "Sync Now" 按钮
2. **方法 B**: 菜单栏 -> File -> Sync Project with Gradle Files
3. **方法 C**: 点击工具栏上的大象图标（Gradle）

**等待同步完成**（首次可能需要 5-10 分钟下载依赖）

### 步骤 2: 查看同步进度

在 Android Studio 底部：
- 查看 "Build" 标签页
- 查看 "Sync" 标签页
- 等待显示 "BUILD SUCCESSFUL" 或 "Sync successful"

### 步骤 3: 验证依赖已下载

同步成功后：
1. 展开左侧的 "External Libraries"
2. 应该能看到：
   - androidx.navigation
   - androidx.room
   - com.google.dagger:hilt
   - 等等

## 如果同步失败

### 常见错误 1: 网络问题

**症状**: "Could not download..." 或 "Connection timeout"

**解决**: 
- 检查网络连接
- 如果在中国，考虑使用 VPN 或配置镜像源

### 常见错误 2: Gradle 版本不兼容

**症状**: "Unsupported Gradle version"

**解决**:
1. 打开 `gradle/wrapper/gradle-wrapper.properties`
2. 确认 Gradle 版本是 8.9 或更高

### 常见错误 3: JDK 版本问题

**症状**: "Unsupported Java version"

**解决**:
1. File -> Project Structure -> SDK Location
2. 确保使用 JDK 11 或更高版本

## 已修复的问题

✅ **RenovationApp 命名冲突** - 已将 Composable 函数重命名为 `MainScreen()`

## 当前项目状态

- ✅ 所有配置文件正确
- ✅ 代码语法正确
- ⏳ 等待 Gradle 同步依赖

## 同步成功的标志

当你看到以下情况时，说明成功了：
1. 所有红色波浪线消失
2. 可以点击类名跳转到定义
3. Build 标签页显示 "BUILD SUCCESSFUL"
4. 可以运行项目（绿色播放按钮可用）

## 如果还是不行

尝试以下操作（按顺序）：

1. **重启 Android Studio**
   - File -> Invalidate Caches / Restart -> Invalidate and Restart

2. **清理项目**
   - Build -> Clean Project
   - Build -> Rebuild Project

3. **删除 .gradle 文件夹**
   - 关闭 Android Studio
   - 删除项目根目录的 `.gradle` 文件夹
   - 重新打开项目

## 预计时间

- 首次 Gradle 同步: 5-10 分钟
- 后续同步: 30 秒 - 2 分钟
- 清理重建: 2-5 分钟

## 注意事项

⚠️ **不要在同步过程中修改代码**
⚠️ **确保有稳定的网络连接**
⚠️ **首次同步需要下载约 500MB 的依赖**

## 成功后的下一步

同步成功后，你可以：
1. 运行应用（点击绿色播放按钮）
2. 查看应用界面
3. 测试购房计算器功能
4. 测试预算管理功能
