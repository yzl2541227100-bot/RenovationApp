# 技术设计文档 - 装小助

## 概述

装小助是一款安卓原生装修全流程工具应用，采用 Kotlin + Jetpack Compose 技术栈开发。应用定位为离线优先、无广告、精准工具，专为 25-45 岁刚需购房/装修人群设计。

### 核心技术特点

- **离线优先架构**: 所有核心功能无需网络连接即可使用
- **本地数据存储**: 使用 Room 数据库实现完全本地化的数据持久化
- **隐私保护**: 零数据上传，所有数据仅存储在用户设备本地
- **高性能**: 冷启动 ≤2 秒，内存占用 ≤200MB，安装包 ≤30MB
- **广泛兼容**: 支持 Android 8.0+，适配折叠屏和平板设备
- **现代化 UI**: 基于 Material Design 3 和 Jetpack Compose 构建

### 技术栈

- **开发语言**: Kotlin 1.9+
- **UI 框架**: Jetpack Compose (Material 3)
- **架构模式**: MVVM + Clean Architecture
- **数据库**: Room 2.6+
- **依赖注入**: Hilt
- **异步处理**: Kotlin Coroutines + Flow
- **导航**: Jetpack Navigation Compose
- **图表库**: MPAndroidChart / Vico
- **PDF 生成**: iText / PdfDocument API
- **Excel 生成**: Apache POI Android
- **支付集成**: 微信支付 SDK、支付宝 SDK


## 架构设计

### 整体架构

应用采用 Clean Architecture 分层架构，结合 MVVM 模式，确保代码的可测试性、可维护性和可扩展性。

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│  (Jetpack Compose UI + ViewModels + Navigation)         │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                     Domain Layer                         │
│     (Use Cases + Domain Models + Repository Interfaces) │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                      Data Layer                          │
│  (Repository Implementations + Room Database + DAOs)     │
└─────────────────────────────────────────────────────────┘
```

### 模块划分

```
app/
├── presentation/          # 表现层
│   ├── navigation/       # 导航配置
│   ├── home/            # 首页模块
│   ├── calculator/      # 购房计算器模块
│   ├── budget/          # 装修预算模块
│   ├── quote/           # 报价对比模块
│   ├── progress/        # 施工进度模块
│   ├── material/        # 材料清单模块
│   ├── profile/         # 个人中心模块
│   └── common/          # 通用 UI 组件
├── domain/               # 领域层
│   ├── model/           # 领域模型
│   ├── usecase/         # 用例
│   └── repository/      # 仓储接口
├── data/                 # 数据层
│   ├── local/           # 本地数据源
│   │   ├── database/    # Room 数据库
│   │   ├── dao/         # 数据访问对象
│   │   └── entity/      # 数据库实体
│   ├── repository/      # 仓储实现
│   └── mapper/          # 数据映射器
└── di/                   # 依赖注入配置
```

### 导航架构

使用 Jetpack Navigation Compose 实现单 Activity 多 Composable 的导航架构。

```kotlin
// 导航路由定义
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Calculator : Screen("calculator")
    object Budget : Screen("budget")
    object Profile : Screen("profile")
    
    // 详情页路由
    object BudgetDetail : Screen("budget/{projectId}")
    object QuoteComparison : Screen("quote/{projectId}")
    object ProgressTracker : Screen("progress/{projectId}")
}

// 底部导航栏配置
val bottomNavItems = listOf(
    Screen.Home,
    Screen.Calculator,
    Screen.Budget,
    Screen.Profile
)
```


## 组件和接口

### 核心组件

#### 1. 购房计算器组件 (PurchaseCalculator)

```kotlin
// 贷款计算用例
interface CalculateLoanUseCase {
    suspend fun calculate(params: LoanParams): LoanResult
}

data class LoanParams(
    val totalPrice: Double,           // 房屋总价
    val downPaymentRatio: Double,     // 首付比例
    val loanYears: Int,               // 贷款年限
    val interestRate: Double,         // 贷款利率
    val loanType: LoanType,           // 贷款类型
    val repaymentMethod: RepaymentMethod // 还款方式
)

data class LoanResult(
    val monthlyPayment: Double,       // 月供
    val totalInterest: Double,        // 总利息
    val totalPayment: Double,         // 还款总额
    val schedule: List<RepaymentScheduleItem> // 还款明细
)

// 税费计算用例
interface CalculateTaxUseCase {
    suspend fun calculate(params: TaxParams): TaxResult
}
```

#### 2. 装修预算管理组件 (BudgetManager)

```kotlin
// 预算项目仓储接口
interface BudgetProjectRepository {
    suspend fun createProject(project: BudgetProject): Long
    suspend fun getProject(id: Long): BudgetProject?
    suspend fun getAllProjects(): List<BudgetProject>
    suspend fun updateProject(project: BudgetProject)
    suspend fun deleteProject(id: Long)
    fun observeProjects(): Flow<List<BudgetProject>>
}

// 预算明细仓储接口
interface BudgetItemRepository {
    suspend fun addItem(item: BudgetItem): Long
    suspend fun getItemsByCategory(projectId: Long, category: BudgetCategory): List<BudgetItem>
    suspend fun updateItem(item: BudgetItem)
    suspend fun deleteItem(id: Long)
    fun observeItems(projectId: Long): Flow<List<BudgetItem>>
}

// 报表生成用例
interface GenerateBudgetReportUseCase {
    suspend fun generate(projectId: Long, dateRange: DateRange?): BudgetReport
}
```

#### 3. 报价对比组件 (QuoteComparator)

```kotlin
// 报价对比仓储接口
interface QuotationRepository {
    suspend fun addQuotation(quotation: Quotation): Long
    suspend fun getQuotations(projectId: Long): List<Quotation>
    suspend fun updateQuotation(quotation: Quotation)
    suspend fun deleteQuotation(id: Long)
}

// 报价分析用例
interface AnalyzeQuotationsUseCase {
    suspend fun analyze(quotations: List<Quotation>): ComparisonReport
}

data class ComparisonReport(
    val summary: QuotationSummary,
    val itemComparisons: List<ItemComparison>,
    val priceAlerts: List<PriceAlert>
)
```

#### 4. 施工进度管理组件 (ProgressTracker)

```kotlin
// 施工进度仓储接口
interface ConstructionProgressRepository {
    suspend fun initializePhases(projectId: Long): List<ConstructionPhase>
    suspend fun getPhases(projectId: Long): List<ConstructionPhase>
    suspend fun updatePhaseStatus(phaseId: Long, status: ConstructionStatus)
    suspend fun updatePhaseDate(phaseId: Long, startDate: LocalDate, endDate: LocalDate)
    fun observeProgress(projectId: Long): Flow<ProgressSummary>
}

// 拍照打卡仓储接口
interface PhotoRecordRepository {
    suspend fun addPhoto(record: PhotoRecord): Long
    suspend fun getPhotos(phaseId: Long): List<PhotoRecord>
    suspend fun deletePhoto(id: Long)
}

// 施工日志仓储接口
interface ConstructionLogRepository {
    suspend fun addLog(log: ConstructionLog): Long
    suspend fun getLogs(phaseId: Long): List<ConstructionLog>
    suspend fun updateLog(log: ConstructionLog)
    suspend fun deleteLog(id: Long)
}
```

#### 5. 材料清单组件 (MaterialListGenerator)

```kotlin
// 材料清单仓储接口
interface MaterialListRepository {
    suspend fun generateList(houseType: HouseType, area: Double): MaterialList
    suspend fun getMaterialList(projectId: Long): MaterialList?
    suspend fun addMaterial(material: Material): Long
    suspend fun updateMaterial(material: Material)
    suspend fun deleteMaterial(id: Long)
}

// 材料比价仓储接口
interface MaterialPriceRepository {
    suspend fun addVendorPrice(price: VendorPrice): Long
    suspend fun getVendorPrices(materialId: Long): List<VendorPrice>
    suspend fun updateVendorPrice(price: VendorPrice)
    suspend fun deleteVendorPrice(id: Long)
}

// 市场参考价查询用例
interface QueryMarketPriceUseCase {
    suspend fun query(materialName: String): PriceRange?
}
```

#### 6. 提醒管理组件 (ReminderManager)

```kotlin
// 提醒仓储接口
interface ReminderRepository {
    suspend fun createReminder(reminder: Reminder): Long
    suspend fun getReminders(type: ReminderType?): List<Reminder>
    suspend fun updateReminder(reminder: Reminder)
    suspend fun deleteReminder(id: Long)
    fun observeUpcomingReminders(): Flow<List<Reminder>>
}

// 提醒调度器接口
interface ReminderScheduler {
    suspend fun scheduleReminder(reminder: Reminder)
    suspend fun cancelReminder(reminderId: Long)
    suspend fun rescheduleReminder(reminder: Reminder)
}
```

#### 7. 数据导出组件 (DataExporter)

```kotlin
// 导出用例接口
interface ExportDataUseCase {
    suspend fun exportToPdf(data: ExportableData, addWatermark: Boolean): File
    suspend fun exportToExcel(data: ExportableData, addWatermark: Boolean): File
}

// 备份恢复用例
interface BackupDataUseCase {
    suspend fun backup(): File
    suspend fun restore(backupFile: File): Result<Unit>
}
```

#### 8. 会员管理组件 (MembershipManager)

```kotlin
// 会员仓储接口
interface MembershipRepository {
    suspend fun getMembershipStatus(): MembershipStatus
    suspend fun updateMembership(status: MembershipStatus)
    fun observeMembershipStatus(): Flow<MembershipStatus>
}

// 支付处理接口
interface PaymentProcessor {
    suspend fun processWeChatPay(plan: MembershipPlan): PaymentResult
    suspend fun processAliPay(plan: MembershipPlan): PaymentResult
}
```

### 通用接口

#### 数据验证器

```kotlin
interface Validator<T> {
    fun validate(data: T): ValidationResult
}

sealed class ValidationResult {
    object Valid : ValidationResult()
    data class Invalid(val errors: List<String>) : ValidationResult()
}
```

#### 数据映射器

```kotlin
interface Mapper<I, O> {
    fun map(input: I): O
}

// 示例：实体到领域模型的映射
class BudgetProjectEntityMapper : Mapper<BudgetProjectEntity, BudgetProject> {
    override fun map(input: BudgetProjectEntity): BudgetProject {
        // 映射逻辑
    }
}
```


## 数据模型

### Room 数据库设计

#### 数据库版本管理

```kotlin
@Database(
    entities = [
        BudgetProjectEntity::class,
        BudgetItemEntity::class,
        QuotationEntity::class,
        QuotationItemEntity::class,
        ConstructionPhaseEntity::class,
        PhotoRecordEntity::class,
        ConstructionLogEntity::class,
        MaterialEntity::class,
        VendorPriceEntity::class,
        ReminderEntity::class,
        LoanCalculationHistoryEntity::class,
        MembershipEntity::class,
        SettingsEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun budgetProjectDao(): BudgetProjectDao
    abstract fun budgetItemDao(): BudgetItemDao
    abstract fun quotationDao(): QuotationDao
    abstract fun constructionProgressDao(): ConstructionProgressDao
    abstract fun materialDao(): MaterialDao
    abstract fun reminderDao(): ReminderDao
    abstract fun calculationHistoryDao(): CalculationHistoryDao
    abstract fun membershipDao(): MembershipDao
    abstract fun settingsDao(): SettingsDao
}
```

### 核心实体定义

#### 1. 装修预算项目

```kotlin
@Entity(tableName = "budget_projects")
data class BudgetProjectEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,                    // 项目名称
    val houseArea: Double,               // 房屋面积
    val totalBudget: Double,             // 预算总额
    val createdAt: Long,                 // 创建时间
    val updatedAt: Long                  // 更新时间
)

@Entity(
    tableName = "budget_items",
    foreignKeys = [
        ForeignKey(
            entity = BudgetProjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("projectId"), Index("category")]
)
data class BudgetItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val projectId: Long,                 // 所属项目 ID
    val category: String,                // 类目（主材、辅材、人工、设计、杂费）
    val itemName: String,                // 项目名称
    val amount: Double,                  // 金额
    val date: Long,                      // 日期
    val note: String?,                   // 备注
    val parentItemId: Long?              // 父项目 ID（用于明细拆分）
)
```

#### 2. 装修报价

```kotlin
@Entity(tableName = "quotations")
data class QuotationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val projectId: Long,                 // 关联项目 ID
    val companyName: String,             // 公司名称
    val totalPrice: Double,              // 总报价
    val createdAt: Long                  // 创建时间
)

@Entity(
    tableName = "quotation_items",
    foreignKeys = [
        ForeignKey(
            entity = QuotationEntity::class,
            parentColumns = ["id"],
            childColumns = ["quotationId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("quotationId")]
)
data class QuotationItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val quotationId: Long,               // 所属报价 ID
    val itemName: String,                // 项目名称
    val category: String,                // 类别（人工、材料、辅料、管理费）
    val unitPrice: Double,               // 单价
    val quantity: Double,                // 数量
    val unit: String,                    // 单位
    val totalPrice: Double               // 小计
)
```

#### 3. 施工进度

```kotlin
@Entity(tableName = "construction_phases")
data class ConstructionPhaseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val projectId: Long,                 // 关联项目 ID
    val phaseName: String,               // 阶段名称
    val phaseOrder: Int,                 // 阶段顺序
    val status: String,                  // 状态（未开始、进行中、已完成、延期）
    val plannedStartDate: Long?,         // 计划开始日期
    val plannedEndDate: Long?,           // 计划结束日期
    val actualStartDate: Long?,          // 实际开始日期
    val actualEndDate: Long?,            // 实际完成日期
    val parentPhaseId: Long?             // 父阶段 ID（用于子节点）
)

@Entity(
    tableName = "photo_records",
    foreignKeys = [
        ForeignKey(
            entity = ConstructionPhaseEntity::class,
            parentColumns = ["id"],
            childColumns = ["phaseId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("phaseId")]
)
data class PhotoRecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val phaseId: Long,                   // 关联阶段 ID
    val photoPath: String,               // 照片路径
    val capturedAt: Long,                // 拍摄时间
    val note: String?                    // 备注
)

@Entity(
    tableName = "construction_logs",
    foreignKeys = [
        ForeignKey(
            entity = ConstructionPhaseEntity::class,
            parentColumns = ["id"],
            childColumns = ["phaseId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("phaseId")]
)
data class ConstructionLogEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val phaseId: Long,                   // 关联阶段 ID
    val content: String,                 // 日志内容
    val logDate: Long,                   // 日志日期
    val createdAt: Long                  // 创建时间
)
```

#### 4. 材料清单

```kotlin
@Entity(tableName = "materials")
data class MaterialEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val projectId: Long,                 // 关联项目 ID
    val materialName: String,            // 材料名称
    val specification: String?,          // 规格
    val quantity: Double,                // 数量
    val unit: String,                    // 单位
    val estimatedPrice: Double?,         // 预估单价
    val category: String                 // 类别
)

@Entity(
    tableName = "vendor_prices",
    foreignKeys = [
        ForeignKey(
            entity = MaterialEntity::class,
            parentColumns = ["id"],
            childColumns = ["materialId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("materialId")]
)
data class VendorPriceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val materialId: Long,                // 关联材料 ID
    val vendorName: String,              // 商家名称
    val unitPrice: Double,               // 单价
    val contactInfo: String?,            // 联系方式
    val note: String?,                   // 备注
    val recordedAt: Long                 // 记录时间
)
```

#### 5. 提醒

```kotlin
@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: String,                    // 类型（施工节点、还款、材料采购）
    val title: String,                   // 标题
    val content: String?,                // 内容
    val reminderTime: Long,              // 提醒时间
    val relatedId: Long?,                // 关联对象 ID
    val isCompleted: Boolean,            // 是否已完成
    val createdAt: Long                  // 创建时间
)
```

#### 6. 贷款计算历史

```kotlin
@Entity(tableName = "loan_calculation_history")
data class LoanCalculationHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val totalPrice: Double,              // 房屋总价
    val downPaymentRatio: Double,        // 首付比例
    val loanYears: Int,                  // 贷款年限
    val interestRate: Double,            // 贷款利率
    val loanType: String,                // 贷款类型
    val repaymentMethod: String,         // 还款方式
    val monthlyPayment: Double,          // 月供
    val totalInterest: Double,           // 总利息
    val calculatedAt: Long               // 计算时间
)
```

#### 7. 会员信息

```kotlin
@Entity(tableName = "membership")
data class MembershipEntity(
    @PrimaryKey
    val id: Long = 1,                    // 固定为 1，单例
    val isPremium: Boolean,              // 是否高级会员
    val expiryDate: Long?,               // 到期时间
    val purchasedAt: Long?               // 购买时间
)
```

#### 8. 应用设置

```kotlin
@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey
    val id: Long = 1,                    // 固定为 1，单例
    val isDarkMode: Boolean,             // 深色模式
    val unit: String,                    // 单位（平方米/平方英尺）
    val currency: String,                // 币种
    val reminderEnabled: Boolean,        // 提醒开关
    val hasCompletedOnboarding: Boolean  // 是否完成新手引导
)
```

### 领域模型

领域模型是业务逻辑层使用的纯 Kotlin 数据类，不包含任何 Room 注解。

```kotlin
// 装修预算项目领域模型
data class BudgetProject(
    val id: Long,
    val name: String,
    val houseArea: Double,
    val totalBudget: Double,
    val items: List<BudgetItem>,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    val totalSpent: Double
        get() = items.sumOf { it.amount }
    
    val remainingBudget: Double
        get() = totalBudget - totalSpent
    
    val spentPercentage: Double
        get() = if (totalBudget > 0) (totalSpent / totalBudget) * 100 else 0.0
}

// 预算明细领域模型
data class BudgetItem(
    val id: Long,
    val projectId: Long,
    val category: BudgetCategory,
    val itemName: String,
    val amount: Double,
    val date: LocalDate,
    val note: String?,
    val subItems: List<BudgetItem>
)

// 预算类目枚举
enum class BudgetCategory(val displayName: String) {
    MAIN_MATERIAL("主材"),
    AUXILIARY_MATERIAL("辅材"),
    LABOR("人工"),
    DESIGN("设计"),
    MISCELLANEOUS("杂费")
}

// 贷款类型枚举
enum class LoanType {
    PROVIDENT_FUND,      // 公积金贷款
    COMMERCIAL,          // 商业贷款
    COMBINATION          // 组合贷款
}

// 还款方式枚举
enum class RepaymentMethod {
    EQUAL_PRINCIPAL_AND_INTEREST,  // 等额本息
    EQUAL_PRINCIPAL                // 等额本金
}

// 施工状态枚举
enum class ConstructionStatus {
    NOT_STARTED,         // 未开始
    IN_PROGRESS,         // 进行中
    COMPLETED,           // 已完成
    DELAYED              // 延期
}

// 提醒类型枚举
enum class ReminderType {
    CONSTRUCTION_PHASE,  // 施工节点
    LOAN_REPAYMENT,      // 还款提醒
    MATERIAL_PURCHASE    // 材料采购
}
```

### 数据关系图

```mermaid
erDiagram
    BudgetProject ||--o{ BudgetItem : contains
    BudgetProject ||--o{ Quotation : has
    BudgetProject ||--o{ ConstructionPhase : tracks
    BudgetProject ||--o{ Material : needs
    
    Quotation ||--o{ QuotationItem : contains
    
    ConstructionPhase ||--o{ PhotoRecord : documents
    ConstructionPhase ||--o{ ConstructionLog : records
    ConstructionPhase ||--o{ Reminder : triggers
    
    Material ||--o{ VendorPrice : compares
    
    BudgetItem ||--o{ BudgetItem : splits
```

