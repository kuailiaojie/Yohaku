# yohaku · 余课 Yohaku Compose UI 库

[余课（classtable）](https://github.com/kuailiaojie/classtable) 的 Compose 设计系统，从应用仓库中独立出来的纯 UI 层。

「该留白的地方，就留白。」—— 暖纸面、三档中性、一抹和色，衬线宋体与等宽数字，配合克制的动效。

## 内容

| 目录 | 内容 |
| --- | --- |
| `ui/src/main/java/com/kxin/classtable/design/Color.kt` | 纸面/中性色板、默认强调色、`accentColor(hex)` |
| `.../Theme.kt` | `YohakuTheme`：Material3 槽位映射、形状与纸面按压反馈 |
| `.../Type.kt` | `YohakuType` 字阶、内置思源宋体与 JetBrains Mono、非 Compose 渲染的 Typeface 助手 |
| `.../Dimens.kt` / `TouchTargets.kt` | 间距、圆角、网格尺寸、44dp 触控热区 |
| `.../YohakuMotion.kt` / `YohakuIndication.kt` | 动效 token、时间线、按压反馈 |
| `.../Oklch.kt` | OKLCh → sRGB 纯色域映射（公开工具，供应用侧课程配色复用） |
| `Yohaku*.kt` | Button、Card、Chip、CheckCircle、Dialog、DatePicker、TimePicker、TextField、Switch、SegmentedControl、BottomNav、NavRail、TopBar、Timeline、Markdown |
| `BrandMark.kt` / `SplashOverlay.kt` | 品牌课程条图形与可编排的开屏过渡（文案由调用方传入） |
| `ui/src/main/res/font/` | 思源宋体 Medium、JetBrains Mono Regular |

**不包含**：业务模型、数据/网络/持久化、导航与页面状态、Android 组件名或 launcher 图标（这些是应用侧的安装契约）。组件全部无状态或只持有局部 UI 状态，颜色/文字/回调由调用方提供。

## 构建与测试

要求：JDK 17、Android SDK 37。`local.properties` 写入 `sdk.dir`（不进仓库）。

```bash
./gradlew :yohaku:assembleDebug \
          :yohaku:testDebugUnitTest \
          :yohaku:lintDebug \
          :yohaku:assembleRelease
```

预览位于 `ui/src/debug/java/.../preview/YohakuPreviews.kt`，用 Android Studio 打开 `ui` 模块即可查看浅色/深色组件画廊与品牌图形。

字体子集：`ui/src/main/res/font/` 内的思源宋体已裁至 GB2312 常用字集。需要重新生成时，把全量 `noto_serif_sc_medium.ttf` 放到 `tools/fonts/`（不入库），安装 `fonttools` 与 `brotli` 后运行 `python tools/subset-font.py`。

## 在 Gradle 项目中使用

本库按 **固定 Git 提交** 消费，主应用通过 submodule + Gradle composite build 保证本地与 CI 使用同一份源码（见 `classtable` 的 `AGENTS.md`）。

```bash
# 在消费方仓库根目录
git submodule add https://github.com/kuailiaojie/Yohaku.git yohaku
git -C yohaku checkout v0.1.0
```

```kotlin
// settings.gradle.kts
includeBuild("yohaku")
```

```kotlin
// app/build.gradle.kts
dependencies {
    implementation("io.github.kuailiaojie:yohaku:0.1.0")
}
```

Gradle 会把该坐标替换为 submodule 中的 `:yohaku` 项目；版本号只用于标识，实际内容由 submodule 的固定提交决定。升级时先更新 submodule 到新 tag，再同步坐标版本。

临时试验也可以用本地 Maven：

```bash
./gradlew :yohaku:publishToMavenLocal
# 消费方加 mavenLocal() 并依赖 io.github.kuailiaojie:yohaku:0.1.0
```

## 版本与发布

- 语义化版本（SemVer），版本号写在 `ui/build.gradle.kts` 的 `version`。
- 发布以 Git tag 为准：`vMAJOR.MINOR.PATCH`；每个 tag 在 `CHANGELOG.md` 有对应条目，并创建 GitHub Release。
- 消费方不跟随 `main` 浮动，始终 pin 到 tag 对应的提交；破坏性变更升 major，新增组件/参数升 minor，修复升 patch。
- CI 在每次 push / PR 执行构建、单元测试与 lint；tag 发布流程见 `.github/workflows/release.yml`。

## 许可证

MIT，见 [LICENSE](LICENSE)。
