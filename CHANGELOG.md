# Changelog

## Unreleased

- 迁入字体子集维护脚本 `tools/subset-font.py`，产物写入 `ui/src/main/res/font/`；源字体不入库。

## 0.1.0 — 2026-12-11

- 从 `kuailiaojie/classtable` 3.14.1 抽取 Yohaku Compose 设计系统。
- 主题、色板、字阶、间距、触控热区、动效与按压反馈。
- Button / Card / Chip / CheckCircle / Dialog / DatePicker / TimePicker / TextField / Switch / SegmentedControl / BottomNav / NavRail / TopBar / Timeline / Markdown 组件。
- 品牌课程条 `BrandMark` 与可编排开屏 `SplashOverlay`（品牌文案参数化）。
- 内置思源宋体 Medium 与 JetBrains Mono；非 Compose 渲染的 Typeface 助手。
- JVM 单元测试（OKLCh 色域/确定性、动效 token、默认强调色）与 Compose 预览。
