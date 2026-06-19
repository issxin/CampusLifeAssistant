# 校园生活助手 APP

## 项目概述
校园生活助手APP是一款为学生用户提供综合校园信息服务的移动应用。通过整合校园资讯、活动报名、失物招领、个人信息管理等功能，帮助学生更好地获取校园资源和参与校园活动。

## 项目背景与设计目标
### 项目背景
- 当前校园内信息分散，学生需要通过多个渠道获取校园资讯、活动信息等，效率较低
- 失物招领信息发布和查询缺乏统一的平台
- 学生个人信息和课程提醒管理不够便捷

### 设计目标
- 建立一个统一的校园生活信息平台，提升学生的校园生活体验
- 简化信息获取流程，提高学生对校园活动的参与度
- 提供便捷的个人信息管理和课程提醒功能

### 主要用户需求
1. **获取校园通知** - 及时获取校园公告和资讯
2. **报名活动** - 方便地参与校园活动
3. **失物招领** - 发布和查看失物招领信息
4. **个人信息管理** - 保存和修改个人信息
5. **课程提醒** - 通过通知提醒课程时间
6. **服务查询** - 查询校园各类服务信息

## 系统结构

### 架构设计
```
┌─────────────────────────────────────────┐
│         用户交互层 (UI Layer)            │
│  MainActivity, NoticeActivity,            │
│  EventRegisterActivity, 等Activity        │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│      业务逻辑层 (Business Logic)         │
│  DataManager, NotificationHelper,        │
│  数据验证、业务流程控制                   │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│      数据访问层 (Data Access Layer)      │
│  SharedPreferences, JSON文件读取          │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│    后台服务层 (Background Service)       │
│  RemindService, BroadcastReceiver        │
│  课程提醒、通知推送                       │
└─────────────────────────────────────────┘
```

### 模块功能说明

#### 1. 校园资讯模块 (NoticeActivity)
- 从本地JSON文件读取校园通知数据
- 以列表形式展示通知标题、发布时间、简要内容
- 支持通知详情查看

#### 2. 活动报名模块 (EventRegisterActivity)
- 用户填写姓名、班级、联系方式等信息
- 选择活动类型和活动名称
- 提交后保存报名信息
- 显示报名结果和报名历史

#### 3. 失物招领模块 (LostFoundActivity)
- 支持发布失物招领信息
- 填写物品名称、丢失地点、联系方式等
- 显示失物招领列表
- 支持搜索和过滤

#### 4. 个人信息模块 (PersonalInfoActivity)
- 用户输入和修改个人信息（姓名、班级、电话、邮箱等）
- 使用SharedPreferences保存多个字段
- 自动加载上次保存的信息
- 显示保存成功提示

#### 5. 课程提醒模块 (RemindService + CourseNotificationReceiver)
- 后台服务定时检查课程信息
- BroadcastReceiver接收提醒信号
- 使用Notification推送课程提醒
- 显示课程时间、地点等信息

#### 6. 服务查询模块 (MainActivity)
- 主页面整合各类校园服务查询
- 快速导航到其他功能模块
- 显示热门服务和最新通知预览

## 主要功能模块图

```
┌─────────────────────────────────────────┐
│         校园生活助手APP                   │
└──────────┬──────────────────────────────┘
           │
     ┌─────┴──────┬────────┬────────┬──────────┐
     │            │        │        │          │
  ┌──▼──┐   ┌────▼──┐ ┌──▼──┐ ┌──▼──┐ ┌───▼──┐
  │校园  │   │活动  │ │失物 │ │个人 │ │课程  │
  │资讯  │   │报名  │ │招领 │ │信息 │ │提醒  │
  └──────┘   └───────┘ └─────┘ └─────┘ └──────┘
     │          │        │        │       │
  ┌──▼──┐   ┌──▼──┐  ┌──▼──┐  ┌──▼──┐  ┌──▼──┐
  │列表 │   │表单 │  │发布 │  │保存 │  │通知 │
  │展示 │   │提交 │  │查看 │  │加载 │  │推送 │
  └──────┘   └─────┘  └─────┘  └─────┘  └─────┘
```

## 运行环境
- **Android API Level**: 21 及以上
- **Build Tool**: Gradle
- **Java Version**: 1.8 及以上
- **IDE**: Android Studio

## 项目文件结构

```
CampusLifeAssistant/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/campuslifeassistant/
│   │   │   │   ├── MainActivity.java                    # 主页面
│   │   │   │   ├── NoticeActivity.java                  # 校园资讯
│   │   │   │   ├── EventRegisterActivity.java           # 活动报名
│   │   │   │   ├── LostFoundActivity.java               # 失物招领
│   │   │   │   ├── PersonalInfoActivity.java            # 个人信息
│   │   │   │   ├── RemindService.java                   # 课程提醒服务
│   │   │   │   ├── CourseNotificationReceiver.java      # 提醒接收器
│   │   │   │   ├── DataManager.java                     # 数据管理器
│   │   │   │   └── NotificationHelper.java              # 通知辅助类
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── activity_notice.xml
│   │   │   │   │   ├── activity_event_register.xml
│   │   │   │   │   ├── activity_lost_found.xml
│   │   │   │   │   └── activity_personal_info.xml
│   │   │   │   ├── drawable/
│   │   │   │   ├── values/
│   │   │   │   │   └── strings.xml
│   │   │   │   └── mipmap/
│   │   │   ├── assets/
│   │   │   │   └── campus_data.json
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── README.md
```

## 快速开始

### 1. 克隆仓库
```bash
git clone https://github.com/issxin/CampusLifeAssistant.git
```

### 2. 使用Android Studio打开项目
- 打开Android Studio
- 选择 File > Open
- 选择项目目录

### 3. 同步Gradle
- Android Studio会自动提示同步Gradle
- 点击 Sync Now

### 4. 运行应用
- 连接Android设备或启动模拟器
- 点击 Run > Run 'app'

## 使用说明

### APP操作流程

#### 1. 首页操作
- 打开APP显示首页（MainActivity）
- 首页包含6个功能按钮和服务信息展示区
- 输入个人基本信息（姓名、班级、电话）
- 点击"保存"按钮保存信息到本地
- 信息自动加载到输入框

#### 2. 校园资讯查看
- 点击"查看通知"按钮进入NoticeActivity
- 显示校园公告和资讯列表
- 列表项包含标题、时间、简要内容
- 点击列表项查看详细内容

#### 3. 活动报名流程
- 点击"报名活动"按钮进入EventRegisterActivity
- 填写姓名、班级、电话、选择活动类型和活动名称
- 点击"提交"按钮提交报名
- 显示报名成功提示和报名信息回显

#### 4. 失物招领操作
- 点击"失物招领"按钮进入LostFoundActivity
- 可选择"发布失物"或"查看失物"
- 发布失物时填写物品信息和联系方式
- 查看失物时显示已发布的失物招领列表

#### 5. 个人信息管理
- 点击"个人信息"按钮进入PersonalInfoActivity
- 查看和修改个人信息（邮箱、宿舍号、专业等）
- 点击"保存"更新信息
- 应用重启时自动加载保存的信息

#### 6. 课程提醒
- 后台RemindService定时检查课程信息
- 当有课程即将开始时，通过Notification推送提醒
- 用户可以点击通知查看课程详细信息

### 主要页面功能说明

#### MainActivity（首页）
- **功能**：显示APP标题、服务信息、快速导航
- **输入控件**：
  - EditText - 姓名输入框（提示文字："请输入姓名"）
  - EditText - 班级输入框（提示文字："请输入班级"）
  - EditText - 联系电话输入框（提示文字："请输入联系电话"）
- **按钮**：保存、查看通知、报名活动、失物招领、个人信息、课程提醒
- **展示区**：显示最新通知和热门服务信息

#### NoticeActivity（校园资讯）
- **功能**：显示校园公告和资讯列表
- **展示内容**：通知标题、发布时间、简要描述
- **数据来源**：本地JSON文件（campus_data.json）
- **交互**：点击列表项查看详细内容

#### EventRegisterActivity（活动报名）
- **功能**：用户报名参加校园活动
- **输入控件**：
  - EditText - 姓名
  - EditText - 班级
  - EditText - 电话
  - Spinner - 活动类型选择
  - EditText - 活动名称
- **按钮**：提交、清空
- **展示**：报名结果和报名历史

#### LostFoundActivity（失物招领）
- **功能**：发布和查看失物招领信息
- **两个模式**：
  - 发布模式：填写物品信息，点击"发布"
  - 查看模式：显示失物招领列表
- **输入控件**：物品名称、丢失地点、特征描述、联系方式
- **展示**：失物列表和物品详情

#### PersonalInfoActivity（个人信息）
- **功能**：管理个人信息
- **输入控件**：
  - EditText - 邮箱
  - EditText - 宿舍号
  - EditText - 专业
  - EditText - 学号
- **按钮**：保存、更新
- **特性**：自动加载上次保存的信息

### 关键代码说明

#### 1. SharedPreferences 数据保存和读取
```java
// 保存数据
SharedPreferences sp = getSharedPreferences("campus_life", MODE_PRIVATE);
SharedPreferences.Editor editor = sp.edit();
editor.putString("name", "张三");
editor.putString("phone", "13800138000");
editor.apply();

// 读取数据
String name = sp.getString("name", "");
String phone = sp.getString("phone", "");
```

#### 2. JSON 数据解析
```java
// 从assets文件夹读取JSON
String jsonStr = loadJsonFromAssets("campus_data.json");
JSONArray jsonArray = new JSONArray(jsonStr);
for (int i = 0; i < jsonArray.length(); i++) {
    JSONObject obj = jsonArray.getJSONObject(i);
    String title = obj.getString("title");
}
```

#### 3. Notification 通知推送
```java
// 创建通知
NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "course_channel")
    .setSmallIcon(R.drawable.ic_launcher_foreground)
    .setContentTitle("课程提醒")
    .setContentText("高数课程即将开始")
    .setPriority(NotificationCompat.PRIORITY_DEFAULT);

// 显示通知
NotificationManagerCompat.from(context).notify(notificationId, builder.build());
```

#### 4. Service 后台运行
```java
// 启动Service
Intent serviceIntent = new Intent(MainActivity.this, RemindService.class);
startService(serviceIntent);

// 在Service中执行定时任务
public int onStartCommand(Intent intent, int flags, int startId) {
    // 执行后台任务
    return START_STICKY;
}
```

### 数��存储说明

#### SharedPreferences 存储字段
- **基本信息**：name（姓名）、class（班级）、phone（电话）、email（邮箱）
- **扩展信息**：dormitory（宿舍）、major（专业）、student_id（学号）
- **活动信息**：event_history（活动报名历史）、lost_items（失物招领信息）

#### JSON 数据格式 (campus_data.json)
```json
[
  {
    "id": 1,
    "title": "2024春季运动会报名开始",
    "time": "2024-05-15",
    "location": "校田径场",
    "content": "欢迎各班级踊跃报名...",
    "type": "notice"
  },
  {
    "id": 2,
    "title": "高等数学课程提醒",
    "time": "每周一 10:00",
    "location": "教室A201",
    "content": "请按时参加课程",
    "type": "course"
  }
]
```

## 技术栈

- **开发语言**：Java
- **UI框架**：Android Framework
- **布局方式**：LinearLayout、RelativeLayout、ConstraintLayout
- **数据存储**：SharedPreferences、JSON
- **后台运行**：Service、BroadcastReceiver
- **通知机制**：Notification、NotificationManager
- **JSON解析**：org.json 或 Gson

## 常见问题

### Q: 应用启动时显示"应用已停止"？
A: 检查AndroidManifest.xml中是否已注册所有Activity和Service。确保权限配置正确。

### Q: 数据保存后再次打开应用数据没有显示？
A: 检查SharedPreferences的key是否一致。确保在onCreate方法中调用了数据加载函数。

### Q: 通知没有显示？
A: 确保已创建Notification Channel（API 26及以上）。检查应用通知权限是否已授予。

### Q: JSON文件无法读取？
A: 确认campus_data.json文件位于assets文件夹中。检查JSON格式是否正确（使用JSON验证工具）。

## 贡献指南

欢迎提交Issue和Pull Request来改进项目！

## 许可证

MIT License

## 联系方式

如有问题，请联系开发者或提交Issue。
