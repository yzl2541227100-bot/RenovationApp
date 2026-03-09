# 需求文档 - 装小助

## 简介

装小助是一个安卓原生装修全流程工具应用，专为 25-45 岁刚需购房/装修人群设计。应用主打「纯离线运行、无广告干扰、极简操作」，采用 Kotlin + Jetpack Compose 开发，支持离线优先架构。核心差异化优势包括：全本地存储无隐私上传、安卓专属优化、简约商务风格、蓝海小众赛道定位。

## 术语表

- **Application**: 装小助安卓应用
- **User**: 使用应用的业主用户
- **Guest_Mode**: 游客模式，无需注册登录即可使用
- **Free_User**: 免费版用户
- **Premium_User**: 高级会员用户
- **Local_Storage**: 安卓本地数据存储系统（Room 数据库）
- **Navigation_Bar**: 底部导航栏（首页、预算计算器、装修管理、我的）
- **Home_Module**: 首页模块
- **Purchase_Calculator**: 购房计算器模块
- **Budget_Manager**: 装修预算管理模块
- **Quote_Comparator**: 装修报价对比模块
- **Progress_Tracker**: 施工进度管理模块
- **Material_List_Generator**: 材料清单生成器模块
- **Profile_Module**: 个人中心模块
- **Quotation**: 装修报价单
- **Budget_Project**: 装修预算项目
- **Budget_Category**: 预算类目（主材、辅材、人工、设计、杂费）
- **Progress_Record**: 施工进度记录
- **Material_List**: 材料清单
- **Loan_Type**: 贷款类型（公积金贷款、商业贷款、组合贷款）
- **Repayment_Method**: 还款方式（等额本息、等额本金）
- **City**: 城市代码
- **House_Type**: 户型（一居、两居、三居等）
- **Decoration_Style**: 装修风格（现代简约、北欧、中式等）
- **Construction_Phase**: 施工阶段（12 大阶段、48 个小节点）
- **Construction_Status**: 施工状态（未开始、进行中、已完成、延期）
- **Photo_Record**: 拍照打卡记录
- **Reminder**: 节点提醒（施工节点、还款提醒、材料采购提醒）
- **Comparison_Report**: 报价对比报表
- **Price_Alert**: 报价猫腻标注（漏项、重复收费、单价虚高）
- **Backup_File**: 数据备份文件
- **Dark_Mode**: 深色模式
- **Unit_Setting**: 单位设置（平方米/平方英尺）
- **Currency_Setting**: 币种设置（人民币/美元等）

## 需求

### 需求 1: 应用导航结构

**用户故事:** 作为用户，我想要通过底部导航栏快速切换主要功能模块，以便高效使用应用。

#### 验收标准

1. THE Application SHALL 提供 Navigation_Bar 包含四个标签页：首页、预算计算器、装修管理、我的
2. WHEN User 点击 Navigation_Bar 中的任意标签，THE Application SHALL 切换到对应模块
3. THE Navigation_Bar SHALL 高亮显示当前激活的标签
4. THE Application SHALL 在切换标签时保持各模块的状态
5. THE Navigation_Bar SHALL 在所有屏幕尺寸下正确显示（包括折叠屏和平板）

### 需求 2: 首页快捷功能

**用户故事:** 作为用户，我想要在首页快速访问常用功能，以便提高使用效率。

#### 验收标准

1. THE Home_Module SHALL 显示五大快捷功能入口：购房计算、装修预算、报价对比、施工进度、材料清单
2. WHEN User 点击任意快捷功能入口，THE Application SHALL 跳转到对应功能模块
3. THE Home_Module SHALL 显示数据概览卡片，包含总预算、已花费、剩余预算、今日待办
4. WHEN 用户数据变更，THE Home_Module SHALL 实时更新数据概览卡片
5. THE Home_Module SHALL 显示提醒区域，包含施工节点提醒、还款提醒、材料采购提醒
6. THE Home_Module SHALL 按时间顺序显示最近 5 条 Reminder

### 需求 3: 新手引导

**用户故事:** 作为首次使用的用户，我想要看到简洁的引导说明，以便快速了解应用功能。

#### 验收标准

1. WHEN User 首次打开 Application，THE Application SHALL 显示新手引导
2. THE Application SHALL 提供 3 步引导：功能介绍、快速上手、开始使用
3. THE Application SHALL 支持 User 跳过新手引导
4. WHEN User 完成或跳过引导，THE Application SHALL 记录引导状态到 Local_Storage
5. THE Application SHALL 在后续启动时不再显示新手引导

### 需求 4: 购房贷款计算

**用户故事:** 作为购房业主，我想要计算不同贷款方案的月供和总利息，以便选择最优的贷款方案。

#### 验收标准

1. THE Purchase_Calculator SHALL 支持公积金贷款、商业贷款、组合贷款三种 Loan_Type
2. THE Purchase_Calculator SHALL 支持等额本息、等额本金两种 Repayment_Method
3. WHEN User 输入房屋总价、首付比例、贷款年限、贷款利率、Repayment_Method，THE Purchase_Calculator SHALL 计算月供金额
4. WHEN User 输入房屋总价、首付比例、贷款年限、贷款利率、Repayment_Method，THE Purchase_Calculator SHALL 计算贷款总利息
5. WHEN User 输入房屋总价、首付比例、贷款年限、贷款利率、Repayment_Method，THE Purchase_Calculator SHALL 生成还款明细表
6. THE Purchase_Calculator SHALL 支持利率浮动调整功能
7. THE Purchase_Calculator SHALL 支持提前还款测算功能
8. THE Purchase_Calculator SHALL 在无网络连接时正常执行所有计算功能
9. WHEN 计算完成，THE Purchase_Calculator SHALL 将计算结果保存到 Local_Storage
10. THE Purchase_Calculator SHALL 保存历史计算记录到 Local_Storage
11. THE Purchase_Calculator SHALL 支持 User 查看和删除历史计算记录

### 需求 2: 购房税费计算

**用户故事:** 作为购房业主，我想要计算购房相关税费，以便准确评估购房总成本。

#### 验收标准

1. WHEN User 输入房屋总价、房屋面积、是否首套房，THE Purchase_Calculator SHALL 计算契税金额
2. WHEN User 输入房屋总价，THE Purchase_Calculator SHALL 计算印花税金额
3. WHEN User 输入房屋面积，THE Purchase_Calculator SHALL 计算维修基金金额
4. THE Purchase_Calculator SHALL 生成税费明细清单
5. WHEN 税费计算完成，THE Purchase_Calculator SHALL 将结果保存到 Local_Storage

### 需求 3: 装修预算项目管理

**用户故事:** 作为装修业主，我想要创建和管理装修预算项目，以便跟踪装修支出。

#### 验收标准

1. WHERE Free_User，THE Budget_Manager SHALL 支持创建 1 个 Budget_Project
2. WHERE Premium_User，THE Budget_Manager SHALL 支持创建多个 Budget_Project
3. WHEN User 创建 Budget_Project，THE Budget_Manager SHALL 要求输入项目名称、房屋面积、预算总额
4. THE Budget_Manager SHALL 为每个 Budget_Project 提供五大基础 Budget_Category：主材、辅材、人工、设计、杂费
5. WHERE Premium_User，THE Budget_Manager SHALL 支持自定义 Budget_Category
6. WHEN Budget_Project 创建或修改，THE Budget_Manager SHALL 将数据保存到 Local_Storage
7. THE Budget_Manager SHALL 支持 User 删除 Budget_Project

### 需求 4: 装修预算明细管理

**用户故事:** 作为装修业主，我想要记录每笔装修支出明细，以便精确控制预算。

#### 验收标准

1. WHEN User 在 Budget_Category 中添加支出明细，THE Budget_Manager SHALL 记录项目名称、金额、日期、备注
2. WHERE Premium_User，THE Budget_Manager SHALL 支持明细拆分功能（将一笔支出拆分为多个子项）
3. THE Budget_Manager SHALL 计算每个 Budget_Category 的已花费金额
4. THE Budget_Manager SHALL 计算 Budget_Project 的总已花费金额
5. THE Budget_Manager SHALL 计算 Budget_Project 的剩余预算
6. WHERE Premium_User，WHEN 某个 Budget_Category 支出超过预算，THE Budget_Manager SHALL 显示超支预警
7. THE Budget_Manager SHALL 支持 User 修改和删除支出明细
8. WHEN 支出明细变更，THE Budget_Manager SHALL 将数据保存到 Local_Storage

### 需求 5: 装修预算报表

**用户故事:** 作为装修业主，我想要查看装修消费报表，以便分析支出结构。

#### 验收标准

1. WHERE Premium_User，THE Budget_Manager SHALL 生成消费报表
2. THE Budget_Manager SHALL 在报表中显示各 Budget_Category 的支出占比（饼图）
3. THE Budget_Manager SHALL 在报表中显示每月支出趋势（折线图）
4. THE Budget_Manager SHALL 在报表中显示支出排行榜（前 10 项）
5. THE Budget_Manager SHALL 支持按日期范围筛选报表数据

### 需求 6: 装修报价对比

**用户故事:** 作为装修业主，我想要对比多家装修公司的报价，以便选择性价比最高的方案。

#### 验收标准

1. THE Quote_Comparator SHALL 支持录入多家装修公司的 Quotation
2. WHEN User 录入 Quotation，THE Quote_Comparator SHALL 要求输入公司名称、总报价、分项报价（人工、材料、辅料、管理费）
3. THE Quote_Comparator SHALL 生成 Comparison_Report 对比各公司的分项报价
4. THE Quote_Comparator SHALL 在 Comparison_Report 中高亮显示每个分项的最低价和最高价
5. THE Quote_Comparator SHALL 自动标注 Price_Alert：漏项、重复收费、单价虚高
6. WHEN 检测到某公司缺少常见项目，THE Quote_Comparator SHALL 标注为漏项
7. WHEN 检测到某公司同一项目重复收费，THE Quote_Comparator SHALL 标注为重复收费
8. WHEN 检测到某公司单价超过市场均价 30%，THE Quote_Comparator SHALL 标注为单价虚高
9. THE Quote_Comparator SHALL 支持导出 Comparison_Report 为 PDF 格式
10. WHEN Quotation 数据变更，THE Quote_Comparator SHALL 将数据保存到 Local_Storage

### 需求 7: 装修报价生成（已废弃，由需求 3-5 替代）

**用户故事:** 作为装修业主，我想要根据户型和风格快速生成装修报价单，以便评估装修预算。

#### 验收标准

1. WHEN User 选择 House_Type、City、Decoration_Style，THE Budget_Manager SHALL 生成基础预算模板
2. THE Budget_Manager SHALL 在预算模板中包含五大 Budget_Category 的参考金额
3. WHEN User 修改预算模板中的任意项目单价或数量，THE Budget_Manager SHALL 实时更新总价
4. THE Budget_Manager SHALL 支持 User 添加自定义项目到预算模板
5. THE Budget_Manager SHALL 支持 User 删除预算模板中的项目
6. WHEN 预算模板生成或修改，THE Budget_Manager SHALL 将数据保存到 Local_Storage
7. THE Budget_Manager SHALL 在无网络连接时正常执行所有预算功能

### 需求 8: 装修预算导出

**用户故事:** 作为装修业主，我想要导出装修预算，以便与装修公司对比或打印查看。

#### 验收标准

1. WHERE Free_User，WHEN User 请求导出 Budget_Project，THE Budget_Manager SHALL 在导出文件中添加水印
2. WHERE Premium_User，WHEN User 请求导出 Budget_Project，THE Budget_Manager SHALL 生成无水印的 PDF 格式文件
3. WHERE Premium_User，WHEN User 请求导出 Budget_Project，THE Budget_Manager SHALL 生成无水印的 Excel 格式文件
4. WHEN 导出完成，THE Budget_Manager SHALL 将文件保存到安卓系统文档目录
5. WHEN 导出完成，THE Budget_Manager SHALL 显示文件保存路径

### 需求 9: 施工进度管理

**用户故事:** 作为装修业主，我想要管理施工进度，以便跟踪装修进展。

#### 验收标准

1. WHEN User 创建装修项目，THE Progress_Tracker SHALL 生成预设的 12 大 Construction_Phase 和 48 个小节点
2. THE Progress_Tracker SHALL 为每个 Construction_Phase 设置预计开始日期和结束日期
3. THE Progress_Tracker SHALL 支持四种 Construction_Status：未开始、进行中、已完成、延期
4. WHEN User 更新任务状态，THE Progress_Tracker SHALL 标记对应的 Construction_Status
5. WHEN User 完成某个任务，THE Progress_Tracker SHALL 记录实际完成时间
6. THE Progress_Tracker SHALL 计算整体装修进度百分比
7. WHEN 任务实际完成时间超过预计结束日期，THE Progress_Tracker SHALL 自动标记为延期状态
8. WHEN 进度数据变更，THE Progress_Tracker SHALL 将数据保存到 Local_Storage

### 需求 10: 施工拍照打卡

**用户故事:** 作为装修业主，我想要为施工节点拍照记录，以便留存施工证据。

#### 验收标准

1. WHERE Premium_User，WHEN User 为某个任务拍照，THE Progress_Tracker SHALL 创建 Photo_Record
2. THE Photo_Record SHALL 包含拍摄时间、关联任务、照片文件路径
3. WHEN Photo_Record 创建，THE Progress_Tracker SHALL 将照片保存到 Local_Storage
4. THE Progress_Tracker SHALL 支持 User 查看某个任务的所有 Photo_Record
5. THE Progress_Tracker SHALL 支持 User 删除 Photo_Record
6. WHERE Free_User，WHEN User 尝试拍照打卡，THE Application SHALL 提示升级到高级会员

### 需求 11: 施工日志

**用户故事:** 作为装修业主，我想要记录施工日志，以便追溯施工细节。

#### 验收标准

1. WHERE Premium_User，THE Progress_Tracker SHALL 支持为每个任务添加施工日志
2. WHEN User 添加施工日志，THE Progress_Tracker SHALL 记录日期、内容、关联任务
3. THE Progress_Tracker SHALL 支持 User 查看、编辑、删除施工日志
4. WHEN 施工日志变更，THE Progress_Tracker SHALL 将数据保存到 Local_Storage

### 需求 12: 施工甘特图

**用户故事:** 作为装修业主，我想要查看施工甘特图，以便直观了解施工时间安排。

#### 验收标准

1. WHERE Premium_User，THE Progress_Tracker SHALL 生成施工甘特图
2. THE Progress_Tracker SHALL 在甘特图中显示所有 Construction_Phase 的时间轴
3. THE Progress_Tracker SHALL 在甘特图中用不同颜色标识不同的 Construction_Status
4. THE Progress_Tracker SHALL 支持在甘特图中拖拽调整任务时间
5. WHEN User 在甘特图中调整任务时间，THE Progress_Tracker SHALL 更新任务的预计开始和结束日期

### 需求 13: 施工节点提醒

**用户故事:** 作为装修业主，我想要设置施工节点提醒，以便及时跟进装修进度。

#### 验收标准

1. WHEN User 为某个任务设置提醒时间，THE Progress_Tracker SHALL 创建 Reminder
2. WHEN Reminder 到达设定时间，THE Progress_Tracker SHALL 发送安卓系统通知
3. THE Progress_Tracker SHALL 支持 User 修改 Reminder 时间
4. THE Progress_Tracker SHALL 支持 User 取消 Reminder
5. THE Progress_Tracker SHALL 支持设置还款提醒和材料采购提醒
6. WHEN Reminder 数据变更，THE Progress_Tracker SHALL 将数据保存到 Local_Storage

### 需求 14: 材料清单生成

**用户故事:** 作为装修业主，我想要根据户型生成材料清单，以便精准采购装修材料。

#### 验收标准

1. WHEN User 选择 House_Type 和房屋面积，THE Material_List_Generator SHALL 自动生成基础 Material_List
2. THE Material_List SHALL 包含材料名称、规格、数量、单位、预估单价
3. THE Material_List_Generator SHALL 支持 User 添加自定义材料到 Material_List
4. THE Material_List_Generator SHALL 支持 User 修改 Material_List 中的材料数量和单价
5. THE Material_List_Generator SHALL 支持 User 删除 Material_List 中的材料
6. THE Material_List_Generator SHALL 计算 Material_List 总价
7. WHEN Material_List 变更，THE Material_List_Generator SHALL 将数据保存到 Local_Storage

### 需求 15: 材料比价记录

**用户故事:** 作为装修业主，我想要记录不同商家的材料价格，以便选择最优惠的采购渠道。

#### 验收标准

1. THE Material_List_Generator SHALL 支持为每种材料记录多个商家的报价
2. WHEN User 添加商家报价，THE Material_List_Generator SHALL 记录商家名称、单价、联系方式、备注
3. THE Material_List_Generator SHALL 在材料清单中高亮显示每种材料的最低价商家
4. THE Material_List_Generator SHALL 支持 User 查看、编辑、删除商家报价
5. WHEN 商家报价变更，THE Material_List_Generator SHALL 将数据保存到 Local_Storage

### 需求 16: 材料市场参考价

**用户故事:** 作为装修业主，我想要查看材料的市场参考价，以便判断商家报价是否合理。

#### 验收标准

1. WHERE Premium_User，THE Material_List_Generator SHALL 提供材料市场参考价查询功能
2. THE Material_List_Generator SHALL 使用本地离线数据包提供市场参考价
3. WHEN User 查询材料市场参考价，THE Material_List_Generator SHALL 显示价格区间（最低价、平均价、最高价）
4. THE Material_List_Generator SHALL 在无网络连接时正常查询市场参考价
5. WHERE Free_User，WHEN User 尝试查询市场参考价，THE Application SHALL 提示升级到高级会员

### 需求 17: 材料清单导出

**用户故事:** 作为装修业主，我想要导出材料清单，以便在建材市场采购时查看。

#### 验收标准

1. WHERE Free_User，WHEN User 请求导出 Material_List，THE Material_List_Generator SHALL 在导出文件中添加水印
2. WHERE Premium_User，WHEN User 请求导出 Material_List，THE Material_List_Generator SHALL 生成无水印的 PDF 格式文件
3. WHERE Premium_User，WHEN User 请求导出 Material_List，THE Material_List_Generator SHALL 生成无水印的 Excel 格式文件
4. WHEN 导出完成，THE Material_List_Generator SHALL 将文件保存到安卓系统文档目录
5. WHEN 导出完成，THE Material_List_Generator SHALL 显示文件保存路径

### 需求 18: 个人中心游客模式

**用户故事:** 作为用户，我想要无需注册登录即可使用应用，以便快速开始使用。

#### 验收标准

1. THE Application SHALL 默认以 Guest_Mode 运行
2. THE Profile_Module SHALL 显示游客身份标识
3. THE Application SHALL 在 Guest_Mode 下提供所有免费版功能
4. THE Application SHALL 不要求 User 提供个人信息或注册账号
5. THE Application SHALL 将 Guest_Mode 下的所有数据保存到 Local_Storage

### 需求 19: 会员中心

**用户故事:** 作为用户，我想要了解会员权益并购买会员，以便使用高级功能。

#### 验收标准

1. THE Profile_Module SHALL 显示会员中心入口
2. WHEN User 进入会员中心，THE Application SHALL 显示免费版和高级会员的功能对比
3. THE Application SHALL 提供三种会员套餐：月度 19.9 元、季度 49.9 元、年度 99.9 元
4. THE Application SHALL 支持微信支付和支付宝支付
5. WHEN User 完成支付，THE Application SHALL 更新用户身份为 Premium_User
6. THE Application SHALL 显示会员到期时间
7. WHEN 会员到期，THE Application SHALL 自动降级为 Free_User

### 需求 20: 数据管理

**用户故事:** 作为用户，我想要管理我的应用数据，以便备份、恢复或清空数据。

#### 验收标准

1. THE Profile_Module SHALL 提供数据备份功能入口
2. THE Profile_Module SHALL 提供数据恢复功能入口
3. THE Profile_Module SHALL 提供数据清空功能入口
4. WHEN User 请求备份数据，THE Application SHALL 将所有用户数据导出为 Backup_File
5. WHEN User 请求恢复数据，THE Application SHALL 从 Backup_File 导入数据到 Local_Storage
6. WHEN User 请求清空数据，THE Application SHALL 显示确认对话框
7. WHEN User 确认清空数据，THE Application SHALL 删除 Local_Storage 中的所有用户数据

### 需求 21: 全局设置

**用户故事:** 作为用户，我想要自定义应用设置，以便适应我的使用习惯。

#### 验收标准

1. THE Profile_Module SHALL 提供设置中心入口
2. THE Application SHALL 支持 Dark_Mode 切换
3. WHEN User 启用 Dark_Mode，THE Application SHALL 将所有界面切换为深色主题
4. THE Application SHALL 支持 Unit_Setting 切换（平方米/平方英尺）
5. THE Application SHALL 支持 Currency_Setting 切换（人民币/美元等）
6. THE Application SHALL 支持提醒开关（启用/禁用所有 Reminder）
7. WHEN 设置变更，THE Application SHALL 将设置保存到 Local_Storage
8. WHEN Application 启动，THE Application SHALL 从 Local_Storage 加载设置

### 需求 22: 用户反馈

**用户故事:** 作为用户，我想要向开发者反馈问题或建议，以便改进应用。

#### 验收标准

1. THE Profile_Module SHALL 提供用户反馈入口
2. WHEN User 提交反馈，THE Application SHALL 收集反馈内容、联系方式（可选）、设备信息
3. THE Application SHALL 支持在无网络时保存反馈到 Local_Storage
4. WHEN 网络可用，THE Application SHALL 自动发送已保存的反馈
5. WHEN 反馈提交成功，THE Application SHALL 显示感谢提示

### 需求 23: 数据持久化

**用户故事:** 作为用户，我想要应用自动保存我的数据，以便下次打开时继续使用。

#### 验收标准

1. THE Application SHALL 使用 Room 数据库将所有用户数据保存到 Local_Storage
2. WHEN Application 启动，THE Application SHALL 从 Local_Storage 加载用户数据
3. THE Application SHALL 在无网络连接时正常读写 Local_Storage
4. IF Local_Storage 读取失败，THEN THE Application SHALL 显示错误提示并使用默认数据
5. IF Local_Storage 写入失败，THEN THE Application SHALL 显示错误提示并重试写入操作

### 需求 24: 数据备份与恢复

**用户故事:** 作为用户，我想要备份和恢复我的数据，以便在更换设备时迁移数据。

#### 验收标准

1. WHEN User 请求备份数据，THE Application SHALL 将所有用户数据导出为 JSON 格式的 Backup_File
2. WHEN 备份完成，THE Application SHALL 将 Backup_File 保存到安卓系统文档目录
3. WHEN User 选择 Backup_File 恢复数据，THE Application SHALL 解析 JSON 文件
4. WHEN Backup_File 格式正确，THE Application SHALL 将数据导入到 Local_Storage
5. IF Backup_File 格式错误，THEN THE Application SHALL 显示错误提示并终止恢复操作
6. WHEN 数据恢复完成，THE Application SHALL 显示成功提示并刷新界面

### 需求 25: 离线优先架构

**用户故事:** 作为用户，我想要应用在无网络时也能正常使用核心功能，以便随时随地使用。

#### 验收标准

1. THE Application SHALL 在无网络连接时执行所有计算功能
2. THE Application SHALL 在无网络连接时读写 Local_Storage
3. THE Application SHALL 在无网络连接时生成和导出文件
4. THE Application SHALL 在无网络连接时创建和查看 Photo_Record
5. THE Application SHALL 在无网络连接时设置和触发 Reminder
6. THE Application SHALL 在无网络连接时查询材料市场参考价（使用本地数据包）
7. THE Application SHALL 不依赖任何云端服务或 API

### 需求 26: 系统权限管理

**用户故事:** 作为用户，我希望应用只申请必要的系统权限，以便保护我的隐私。

#### 验收标准

1. THE Application SHALL 仅申请存储权限（用于保存导出文件和照片）
2. THE Application SHALL 仅申请日历权限（用于设置 Reminder）
3. WHEN User 拒绝存储权限，THE Application SHALL 禁用导出和拍照功能
4. WHEN User 拒绝日历权限，THE Application SHALL 禁用 Reminder 功能
5. THE Application SHALL 不申请网络权限、位置权限、通讯录权限等其他权限

### 需求 27: 屏幕适配

**用户故事:** 作为用户，我想要应用在不同设备上都能正常显示，以便在任何设备上使用。

#### 验收标准

1. THE Application SHALL 适配折叠屏设备
2. THE Application SHALL 适配平板设备
3. THE Application SHALL 适配不同屏幕尺寸（从 5 英寸到 12 英寸）
4. THE Application SHALL 适配不同屏幕比例（16:9、18:9、20:9 等）
5. THE Application SHALL 在横屏模式下正确显示所有界面
6. THE Application SHALL 在竖屏模式下正确显示所有界面

### 需求 28: 性能要求

**用户故事:** 作为用户，我想要应用快速启动和流畅运行，以便获得良好的使用体验。

#### 验收标准

1. THE Application SHALL 安装包大小不超过 30MB
2. WHEN Application 冷启动，THE Application SHALL 在 2 秒内显示首页
3. WHILE Application 运行，THE Application SHALL 内存占用不超过 200MB
4. WHEN User 切换界面，THE Application SHALL 在 300 毫秒内完成切换
5. WHEN User 执行计算操作，THE Application SHALL 在 100 毫秒内返回结果
6. THE Application SHALL 在低端设备（2GB 内存）上流畅运行

### 需求 29: 兼容性要求

**用户故事:** 作为用户，我想要应用兼容我的安卓设备，以便正常使用。

#### 验收标准

1. THE Application SHALL 支持 Android 8.0 及以上版本
2. THE Application SHALL 适配主流安卓品牌（华为、小米、OPPO、vivo、三星等）
3. THE Application SHALL 在不同安卓版本上保持一致的功能和界面
4. THE Application SHALL 处理不同厂商的系统定制差异
5. THE Application SHALL 在系统深色模式下正确显示

### 需求 30: 安全与隐私

**用户故事:** 作为用户，我想要我的数据安全且隐私受保护，以便放心使用应用。

#### 验收标准

1. THE Application SHALL 将所有用户数据存储在 Local_Storage
2. THE Application SHALL 不上传任何用户数据到云端服务器
3. THE Application SHALL 不收集用户隐私信息（位置、通讯录、通话记录等）
4. THE Application SHALL 不包含任何第三方广告 SDK
5. THE Application SHALL 不包含任何数据统计或分析 SDK
6. THE Application SHALL 在应用卸载时自动删除所有 Local_Storage 数据

### 需求 31: UI 设计规范

**用户故事:** 作为用户，我想要应用界面简洁美观，以便获得舒适的视觉体验。

#### 验收标准

1. THE Application SHALL 采用简约商务风格设计
2. THE Application SHALL 使用浅蓝色（#2196F3）作为主色调
3. THE Application SHALL 使用白色（#FFFFFF）作为背景色
4. THE Application SHALL 使用 Material Design 3 设计规范
5. THE Application SHALL 提供浅色主题和深色主题
6. THE Application SHALL 使用清晰易读的字体（思源黑体或系统默认字体）
7. THE Application SHALL 保持界面元素间距一致（8dp 网格系统）

### 需求 32: 会员功能差异

**用户故事:** 作为产品管理者，我想要明确免费版和高级会员的功能差异，以便实现商业变现。

#### 验收标准

1. WHERE Free_User，THE Application SHALL 限制创建 1 个 Budget_Project
2. WHERE Free_User，THE Application SHALL 在导出文件时添加水印
3. WHERE Free_User，THE Application SHALL 禁用拍照打卡功能
4. WHERE Free_User，THE Application SHALL 禁用施工日志功能
5. WHERE Free_User，THE Application SHALL 禁用施工甘特图功能
6. WHERE Free_User，THE Application SHALL 禁用材料市场参考价查询功能
7. WHERE Free_User，THE Application SHALL 禁用自定义 Budget_Category 功能
8. WHERE Free_User，THE Application SHALL 禁用预算明细拆分功能
9. WHERE Free_User，THE Application SHALL 禁用超支预警功能
10. WHERE Free_User，THE Application SHALL 禁用消费报表功能
11. WHERE Premium_User，THE Application SHALL 解锁所有高级功能
12. WHERE Premium_User，THE Application SHALL 提供无水印导出
