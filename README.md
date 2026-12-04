# FlowerLauncher

**以搜索为核心的极简 Android 桌面启动器 | A search-first, minimalist Android launcher**

[中文介绍](#中文介绍) · [共同开发](#欢迎共同开发) · [English](#english) · [Contributing](#contributing--lets-build-flowerlauncher-together) · [构建 / Build](#构建--build) · [反馈 / Issues](https://github.com/justsosdsds/flowerlauncher/issues) · [许可证 / License](#开源许可证--license)

[![License: GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-blue.svg)](LICENSE)
![Android](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-UI-4285F4?logo=jetpackcompose&logoColor=white)

## 中文介绍

FlowerLauncher 是一款以快速搜索、连续手势和个性化为核心的 Android 第三方桌面（Launcher）。它借鉴 iOS Spotlight 的下拉搜索交互，同时保留 Android 桌面的开放性：你可以从一个没有图标的极简主页出发，下滑搜索本地应用，或者通过自定义搜索目标直接进入指定应用和网站。

**让搜索成为手机的入口，而不是在图标之间寻找入口。**

### 核心功能

#### 搜索优先：从桌面直达应用与服务

- **Spotlight 式下拉搜索**：从主页下滑进入搜索，自动唤起键盘，快速查找并启动应用。
- **本地应用搜索**：按应用名称、别名及包名查找，支持精确、前缀和包含匹配。
- **自定义跨应用搜索**：配置搜索目标、URL Scheme、Deep Link 和网页搜索地址，将关键词交给相应的应用或网站。
- **搜索指令与分组**：自定义斜杠前缀、搜索目标分组、主地址和备用地址，支持按前缀快速选择搜索服务。
- **搜索服务预设**：提供百度、Google、Play Store、酷安、APKPure、F-Droid 等可选预设。
- **搜索框个性化**：可调整颜色、圆角、高度和透明度。

#### 手势与动画：让每一次滑动连续自然

- 主页、搜索页和应用抽屉之间的垂直手势切换。
- 跟手动画、可打断动画、连续手势衔接和橡皮筋回弹。
- 搜索页面与键盘联动，可在输入和展开浏览之间切换。
- 可调手势灵敏度、回弹时长、触发阈值与触觉反馈。
- 支持壁纸模糊、背景暗化以及半透明界面效果。

#### 极简桌面与个性化

- 支持空白桌面，也可以添加应用、文件夹及 Android 系统小部件。
- 支持多页布局、默认主页和布局锁定。
- 可选桌面时钟，自定义字体、字重、字号、颜色及位置。
- 自定义应用抽屉列数、图标大小、间距、标签、图标形状及背景。
- 支持应用重命名、隐藏与黑名单，管理桌面和搜索中出现的应用。
- 可调全局界面缩放、壁纸模糊强度及背景暗化。

### 自定义搜索示例

搜索目标支持使用 `{q}` 作为关键词占位符。用户可以自行配置下列目标（示例不是默认配置）：

| 搜索目标 | 自定义前缀示例 | URL 模板 |
| --- | --- | --- |
| Google | `/g` | `https://www.google.com/search?q={q}` |
| 百度 | `/bd` | `https://www.baidu.com/s?wd={q}` |
| GitHub | `/gh` | `https://github.com/search?q={q}` |

配置后，在桌面搜索中输入对应前缀和关键词，例如 `/gh android launcher`，即可选择对应的搜索目标。也可为支持 Deep Link 的第三方应用自行配置跳转地址；具体能否打开取决于目标应用及其链接支持情况。

这里的跨应用搜索是指将查询交给指定应用或网站，并不意味着能够读取所有第三方应用内部的数据。

### 适合哪些用户？

- 想在 Android 上获得类似 iOS Spotlight 下拉搜索体验的人。
- 喜欢极简、无图标或搜索驱动桌面的人。
- 重视跟手动画、手势操作与连续过渡体验的人。
- 希望在一个入口配置多个搜索引擎、网站及应用深度链接的人。
- 希望细粒度调整桌面、搜索框和应用抽屉外观的人。

### 欢迎共同开发

参与方式与开发流程详见 [CONTRIBUTING.md](CONTRIBUTING.md)。

我非常希望 FlowerLauncher 不只是我一个人的项目，而是一个由使用者和开发者共同探索、共同完善的项目。

我相信，一个真正好用的 Android 桌面，需要来自不同用户的想法、经验和创造力。无论你擅长 Kotlin、Jetpack Compose、交互动画、性能优化、UI/UX 设计，还是仅仅对手机桌面有自己的想法，我都真诚欢迎你的参与。

你可以通过以下方式参与：

- 在 [Issues](https://github.com/justsosdsds/flowerlauncher/issues) 中提出功能建议、反馈 Bug 或分享使用体验。
- 参与交互设计、搜索功能、手势动画、性能与兼容性等方面的讨论和改进。
- Fork 仓库并提交 [Pull Request](https://github.com/justsosdsds/flowerlauncher/pulls)，共同完善代码、文档和翻译。

即使只是一条建议、一个小修复，也有价值。不需要是资深开发者才有资格参与。

**我期待的不仅是更多人使用 FlowerLauncher，更希望有更多人参与塑造它。让我们一起做出一款真正好用、自由且有独特交互体验的 Android 桌面。**

## English

FlowerLauncher is a **search-first Android home screen replacement** featuring iOS-inspired Spotlight search, fluid gesture-driven transitions, a minimalist home screen, and customizable search shortcuts.

Instead of navigating crowded icon grids, swipe down to search your installed apps or route your query to a website or supported external app.

### Features

- **Spotlight-style app search:** swipe down from the home screen, reveal the keyboard automatically, and search installed apps by name, alias, or package name.
- **Custom search targets:** configure search engines, URL templates, URL schemes, deep links, fallback URLs, slash-prefix shortcuts, and search groups.
- **Fluid gestures and animations:** interactive, interruptible transitions, rubber-band rebound, keyboard-aware search, and adjustable haptic feedback.
- **Minimalist home screen:** optional icon-free layout, multi-page home screens, folders, Android widgets, and a customizable clock.
- **Customizable app drawer:** adjustable columns, icon sizes, spacing, labels, icon shapes, and background.
- **App organization:** rename, hide, or block apps from launcher surfaces.
- **Visual personalization:** wallpaper blur, background dimming, translucent surfaces, adjustable search bar appearance, and global UI scaling.

Custom search targets forward queries to configured apps or websites; they do not provide unrestricted access to third-party app data.

### Contributing — Let's build FlowerLauncher together

See [CONTRIBUTING.md](CONTRIBUTING.md) for contribution and development guidelines.

I sincerely hope FlowerLauncher becomes more than a one-person project: a collaborative effort shaped by both users and developers.

Whether you work with Kotlin, Jetpack Compose, gesture animations, performance optimization, UI/UX design, or simply have ideas about how an Android launcher should work, your contribution is welcome.

- Share feature ideas, bug reports, and feedback through [Issues](https://github.com/justsosdsds/flowerlauncher/issues).
- Help improve search, gesture interactions, animations, performance, accessibility, and device compatibility.
- Fork the repository and submit a [Pull Request](https://github.com/justsosdsds/flowerlauncher/pulls) to improve the code, documentation, or translations.

Every contribution matters, however small. You do not need to be an experienced developer to participate.

**I hope not only that more people use FlowerLauncher, but also that more people help shape its future. Together, we can build a genuinely useful, customizable Android launcher with a distinctive interaction experience.**

## 安装 / Installation

- 系统要求 / Minimum Android version: **Android 8.0 (API 26)**.
- 查看 [GitHub Releases](https://github.com/justsosdsds/flowerlauncher/releases) 是否有可用的 APK；若暂无发布包，可从源码构建。
- 安装后，在 Android 系统的默认应用设置中将 FlowerLauncher 设为默认主屏幕应用（桌面）。
- Check GitHub Releases for published APKs, or build from source. After installing, select FlowerLauncher as your default home app.

## 构建 / Build

技术栈 / Tech stack: Kotlin, Jetpack Compose, Material 3, Android SDK.

Requirements: JDK 17, Android SDK 36, and Gradle dependencies.

```bash
git clone https://github.com/justsosdsds/flowerlauncher.git
cd flowerlauncher
./gradlew assembleDebug
```

Windows: `gradlew.bat assembleDebug`.

APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## 开发状态 / Development status

FlowerLauncher 正在持续开发，尤其关注主页、搜索、键盘和应用抽屉之间的手势协调及动画体验。不同 Android 版本和设备的实际体验可能有所差异。

The project is under active development. Gesture behavior, keyboard handling, and visual effects may vary by device and Android version.

- [最新版本开发说明 / V73 development notes](README_V73_START_HERE.md)
- [问题反馈与功能建议 / Issues](https://github.com/justsosdsds/flowerlauncher/issues)

如果你正在寻找一款支持下滑搜索、Spotlight 式交互、极简桌面、自定义 URL Scheme 和跟手动画的 Android Launcher，欢迎体验 FlowerLauncher，并在 Issues 中分享你的建议。

If you are looking for a minimalist Android launcher with Spotlight-style search, custom deep-link shortcuts, and interactive gesture animations, try FlowerLauncher and share your feedback.

## 开源许可证 / License

FlowerLauncher 采用 [GNU General Public License v3.0（GPL-3.0-only）](LICENSE) 开源许可证。

我们欢迎自由使用、学习、修改和分发 FlowerLauncher，包括商业使用。如果你向他人分发受 GPL-3.0 约束的原版或修改版软件，必须遵守许可证规定，包括保留版权及许可证声明，并按要求提供相应源代码。仅在私人范围内修改和使用不要求公开修改内容。

我们希望通过 GPL-3.0 让社区共同积累的改进保持开放，让更多用户和开发者受益。欢迎通过 Issue 和 Pull Request 分享改进，但许可证并不强制将修改提交给原仓库。

FlowerLauncher is licensed under the [GNU General Public License v3.0 (GPL-3.0-only)](LICENSE). You are free to use, study, modify, and redistribute the software, including for commercial purposes, subject to the license conditions. Distribution of covered original or modified software must comply with GPLv3, including preservation of notices and provision of corresponding source code as required. Private modifications need not be published. Contributions back to this repository are encouraged, not required by the license.

Third-party components remain subject to their respective licenses. See [LICENSE](LICENSE) for the full license terms.
