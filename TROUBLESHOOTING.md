# 故障排除指南

## 依赖找不到的问题

如果你看到以下错误：
- `androidx.navigation` 找不到
- `room` 找不到
- `libs.plugins.hilt` 找不到
- `ksp` 找不到

### 解决方案

#### 1. 同步 Gradle 依赖

在 Android Studio 中：
1. 点击顶部菜单 `File` -> `Sync Project with Gradle Files`
2. 或者点击工具栏上的 "Sync Now" 按钮（如果出现提示）
3. 等待 Gradle 下载所有依赖（首次可能需要几分钟）

#### 2. 清理并重建项目

如果同步后仍有问题：
1. 点击 `Build` -> `Clean Project`
2. 等待清理完成
3. 点击 `Build` -> `Rebuild Project`

#### 3. 检查网络连接

Gradle 需要从 Maven Central 和 Google Maven 下载依赖：
- 确保你的网络连接正常
- 如果在中国大陆，可能需要配置镜像源

#### 4. 配置 Gradle 镜像（可选，适用于中国大陆用户）

如果下载速度很慢，可以在 `settings.gradle.kts` 中添加阿里云镜像：

```kotlin
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        google()
        mavenCentral()
    }
}
```

#### 5. 检查 Gradle 版本

确保你的 Android Studio 版本支持：
- Gradle 8.9+
- Kotlin 2.0.21
- AGP 8.9.1

如果版本太旧，请更新 Android Studio。

#### 6. 删除缓存重新下载

如果以上都不行，尝试：
1. 关闭 Android Studio
2. 删除项目根目录下的 `.gradle` 文件夹
3. 删除用户目录下的 `.gradle` 文件夹（Windows: `C:\Users\你的用户名\.gradle`）
4. 重新打开项目，让 Gradle 重新下载所有依赖

## 常见错误

### 错误 1: RenovationApp 命名冲突

**已修复**：Composable 函数已重命名为 `MainScreen()`

### 错误 2: Cannot resolve symbol 'hilt'

**原因**：Hilt 依赖未下载

**解决**：执行上述步骤 1-2

### 错误 3: Cannot resolve symbol 'room'

**原因**：Room 依赖未下载

**解决**：执行上述步骤 1-2

### 错误 4: KSP plugin not found

**原因**：KSP 插件未下载

**解决**：执行上述步骤 1-2

## 验证依赖是否正确

在 Android Studio 的 Terminal 中运行：

```bash
./gradlew dependencies
```

这会显示所有依赖的下载状态。

## 最小可运行版本

如果你想先运行一个最小版本，可以暂时注释掉一些依赖：

1. 在 `app/build.gradle.kts` 中暂时注释掉 Hilt 和 Room
2. 修改代码移除 Hilt 注解
3. 使用简单的内存存储替代数据库

但建议还是先尝试同步 Gradle 依赖。

## 需要帮助？

如果以上方法都不行，请检查：
1. Android Studio 版本（建议使用最新稳定版）
2. JDK 版本（需要 JDK 11 或更高）
3. 网络连接状态
4. 防火墙设置

## 预期的项目结构

同步成功后，你应该能看到：
- External Libraries 中包含所有依赖
- 代码中的导入语句不再报红
- 可以正常编译和运行项目
