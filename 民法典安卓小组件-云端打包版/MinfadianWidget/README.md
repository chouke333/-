# ⚖️ 每日民法典 · 安卓桌面小组件

一个纯原生 Android 桌面小组件（AppWidget），每天自动在桌面推送一条《民法典》精选条款。
技术栈：Kotlin + Jetpack Glance（官方推荐的新小组件框架，Compose 风格写法，底层兼容 API 23+）。

## 功能
- **每日自动换一条**：按日期确定性随机，同一天始终同一条，隔天自动更新。
- **45 条精选条款**：覆盖总则 / 物权 / 合同 / 人格权 / 婚姻家庭 / 继承 / 侵权责任 七编。
- **白话要点**：每条配一句通俗解读（高空抛物、离婚冷静期、打印遗嘱、小区广告收益等热点）。
- **点击打开说明页**。
- 纯离线运行，不联网、不上传任何数据。

## 如何构建安装

### 方式一：Android Studio（推荐）
1. 打开 Android Studio → `Open` → 选中本 `MinfadianWidget` 文件夹。
2. 等 Gradle 同步完成（首次会下载依赖，需联网）。
3. 菜单 `Build → Build Bundle(s)/APK(s) → Build APK(s)`。
4. 产物在 `app/build/outputs/apk/debug/app-debug.apk`，传到手机安装即可。
5. 也可直接点 `Run`（▶）连手机真机调试安装。

### 方式二：命令行（需本机装好 Android SDK + JDK 17）
```bash
cd MinfadianWidget
# 确保已设 ANDROID_HOME，或在本目录建 local.properties：
#   sdk.dir=/你的/Android/SDK 路径
./gradlew assembleDebug
# 产物：app/build/outputs/apk/debug/app-debug.apk
```

## 如何使用
1. 安装 APK 后，**回到手机桌面**。
2. **长按桌面空白处** → 「小组件 / 微件 / Widgets」。
3. 找到「**每日民法典**」→ 拖到桌面 → 松手。
4. 小组件即刻显示当天条款，每天自动更新。

> 不同品牌桌面入口略有差异：华为/荣耀为「窗口小工具」，小米为「添加小部件」，OPPO/vivo 为「桌面插件/微件」，原生为「Widgets」。

## 目录结构
```
MinfadianWidget/
├── build.gradle                 # 顶层
├── settings.gradle
├── gradle.properties
└── app/
    ├── build.gradle             # 依赖：glance-appwidget / glance-material3
    └── src/main/
        ├── AndroidManifest.xml  # 声明 Receiver + 主 Activity
        ├── java/com/example/minfadian/
        │   ├── MainActivity.kt              # 极简说明页
        │   ├── data/LawData.kt             # 45 条法条数据 + 每日随机逻辑
        │   └── widget/MinfadianWidget.kt   # Glance 小组件核心
        └── res/
            ├── xml/minfadian_widget_info.xml   # 小组件尺寸/更新频率
            ├── layout/glance_loading.xml       # Glance 必需占位布局
            ├── drawable/                        # 图标 + 预览图
            └── values/                          # 字符串 + 主题
```

## 可自定义
- **换/加法条**：编辑 `LawData.kt` 的 `items` 列表。
- **更新频率**：改 `minfadian_widget_info.xml` 的 `updatePeriodMillis`（系统最小约 30 分钟；真正“每天换”由代码按日期计算，不依赖该频率）。
- **主题色**：改 `MinfadianWidget.kt` 里的 `SEAL_RED`。

## 说明
- minSdk 23（Android 6.0+），targetSdk 34。
- 依赖通过 Google Maven 下载，首次构建需联网。
- 条款原文依据《中华人民共和国民法典》(2021-01-01 施行)，要点为通俗解读，具体适用以官方文本及专业法律意见为准。
