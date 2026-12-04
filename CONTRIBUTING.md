# 贡献指南 / Contributing to FlowerLauncher

感谢你愿意参与 FlowerLauncher！我们希望它成为由用户和开发者共同改进的 Android 桌面。任何有建设性的建议、反馈、设计或代码贡献都值得欢迎。

Thank you for helping improve FlowerLauncher! Contributions from users, developers, designers, and translators are welcome.

## 中文

### 如何参与

- 在 [Issues](https://github.com/justsosdsds/flowerlauncher/issues) 中反馈问题、提出功能建议或分享使用体验。提交前请搜索已有问题，避免重复。
- 优先欢迎搜索体验、跟手动画、手势协调、键盘交互、桌面个性化、性能、无障碍及设备兼容性方面的改进。
- 文档、翻译、界面设计和测试同样重要，不需要具备编程经验才能参与。
- 较大的功能或架构变更，建议先开 Issue 讨论设计方案，再开始实现。

### 反馈问题

请尽量提供：

- 手机型号、Android 版本和 FlowerLauncher 版本或提交 SHA。
- 可复现的操作步骤、预期行为及实际行为。
- 必要时提供截图、录屏或相关日志；提交前请移除个人信息、密钥和其他敏感数据。
- 如果问题与搜索、手势或键盘有关，请注明所用输入法、系统导航方式及相关设置。

### 本地开发

需要 JDK 17、Android SDK 36，以及可用的 Gradle 依赖。项目采用 Kotlin、Jetpack Compose 与 Material 3。

1. Fork 本仓库并克隆自己的 Fork。
2. 基于最新的 main 创建独立分支，例如 `fix/search-keyboard` 或 `feat/home-clock`。
3. 修改代码，遵循现有项目结构和命名风格。
4. 构建并运行相关测试（见下方命令）。
5. 提交并推送分支，向原仓库的 main 发起 Pull Request。

### 提交 PR

- 保持改动聚焦，避免混入无关重构和格式化。
- 说明改动原因、实现方式、测试情况及已知限制；如关联 Issue，可在说明中写明。
- UI 或动画改动建议附上前后对比截图或录屏，并测试手势反向、连续滑动、动画中断及键盘显示/隐藏等场景。
- 不提交构建缓存、APK、ZIP、`local.properties`、个人日志、签名密钥或凭据。
- 无法完成构建或真机测试时，请如实说明，不要将未运行的检查标记为通过。

### 社区交流

尊重不同观点，围绕问题本身讨论。欢迎初次贡献者，也欢迎指出现有设计的不足。请仅提交自己有权提供的内容。

### 贡献授权

FlowerLauncher 使用 [GPL-3.0-only](LICENSE) 许可证。提交贡献即表示你同意将你的贡献按照项目相同的许可证提供，并确认自己有权这样做。请遵守第三方代码、素材和依赖的许可证要求，保留必要的版权及授权声明，不要提交与项目许可证不兼容的内容。

GPL-3.0 允许使用、修改和商业分发；分发受其约束的修改版时，需按照许可证要求提供对应源代码。欢迎将改进提交给本仓库，但并非强制要求。完整条款请参阅 [LICENSE](LICENSE)。

## English

### Ways to contribute

- Search existing [Issues](https://github.com/justsosdsds/flowerlauncher/issues) before reporting a bug or requesting a feature.
- Help improve app search, interactive gesture animations, keyboard handling, home screen customization, performance, accessibility, and device compatibility.
- Documentation, translations, design feedback, and testing are equally welcome.
- For substantial features or architectural changes, consider opening an issue to discuss the proposal first.

### Bug reports

Include your device model, Android version, FlowerLauncher version or commit SHA, reproducible steps, and expected versus actual behavior. Screenshots, recordings, and relevant logs can help. Remove personal data and secrets before sharing. For gesture and keyboard issues, mention your keyboard, navigation mode, and relevant settings.

### Development workflow

1. Fork and clone the repository.
2. Create a focused branch from main, such as `fix/search-keyboard`.
3. Make changes following the existing Kotlin and Compose code style.
4. Build and run the relevant tests using the commands below.
5. Push your branch and open a Pull Request targeting main.

### Pull request guidelines

- Keep changes focused and explain the motivation, implementation, and test results.
- Link related issues where applicable.
- Include screenshots or recordings for visible UI changes; check gesture reversals, interrupted transitions, and keyboard interactions.
- Do not commit build outputs, APKs, archives, local settings, private logs, signing keys, or credentials.
- Clearly disclose any tests that could not be run.

Treat fellow contributors with respect. Beginners are welcome. Only contribute material you are authorized to share.

### Contribution licensing

FlowerLauncher is licensed under [GPL-3.0-only](LICENSE). By submitting a contribution, you agree to license your contribution under the same license and confirm that you have the right to do so. Respect third-party licenses, preserve required notices, and do not submit material with incompatible licensing terms.

GPLv3 permits use, modification, and commercial distribution, subject to its conditions. Distribution of covered modified software requires provision of corresponding source code as specified by the license. Contributions back to this repository are welcome but not mandatory under GPLv3. See [LICENSE](LICENSE) for the full terms.

## 构建与测试 / Build and test

macOS / Linux:

```bash
./gradlew :app:assembleDebug --no-daemon --console=plain
./gradlew test --no-daemon --console=plain
```

Windows (PowerShell):

```powershell
.\gradlew.bat :app:assembleDebug --no-daemon --console=plain
.\gradlew.bat test --no-daemon --console=plain
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

See [README.md](README.md) and [AGENTS.md](AGENTS.md) for project details and repository-specific development conventions.

**让我们一起塑造 FlowerLauncher。 / Let's shape the future of FlowerLauncher together.**
