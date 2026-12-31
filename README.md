# 飞牛音乐-TV（Android TV 独立版）

> **原作者与项目来源**
>
> 本项目是基于 [QiaoKes/fn-music-tv](https://github.com/QiaoKes/fn-music-tv) 的 TV 版本，原作者为 **Tag mig hånden（QiaoKes）**。
>
> - 原作者仓库：<https://github.com/QiaoKes/fn-music-tv>
> - 本仓库不是原作者官方仓库，也不代表原作者；原项目代码、设计和相关权利归原作者所有。
> - TV 版维护：Hydra（GitHub [Freya700](https://github.com/Freya700)）
>
> 本项目为第三方客户端，与飞牛官方无关。

## TV 版信息

- 包名：`com.trimtv.music`（TV 独立包名）
- 应用名称：`飞牛音乐TV版`
- 启动页标题：`飞牛音乐TV版`
- 版本：`1.1.17-tv`（versionCode `43`）
- 最低 Android：API 23；targetSdk / compileSdk：36
- 默认分支：`main`
- 许可证：[GPL-3.0](LICENSE)

本仓库只提交 TV 版运行与编译所需的源码、构建脚本、资源、测试和 GPL 许可证。构建产物、依赖缓存、签名密钥和本地配置不进入 Git 历史。

## 安装与启动

### 直接安装

1. 打开 [飞牛音乐TV版 1.1.17 Release](https://github.com/Freya700/fn-music-tv-androidtv/releases/tag/v1.1.17-tv)，下载当前版本安装包：
   [fn-music-tv-1.1.17.apk](https://github.com/Freya700/fn-music-tv-androidtv/releases/download/v1.1.17-tv/fn-music-tv-1.1.17.apk)
2. 在 Android TV 上允许当前文件管理器或安装器安装未知来源应用。
3. 打开下载的 APK 并安装。

也可以使用 ADB 覆盖安装：

```sh
adb install -r fn-music-tv-1.1.17.apk
```

当前发布包使用 Android Debug 签名，适合侧载和个人安装；本仓库不包含任何签名密钥。

> **TV 版从旧包名切换为 `com.trimtv.music` 后，安装前必须卸载旧 TV 版。**
>
> 旧 TV 版包名为 `com.fnmusic.tv`，与新包名不同，无法覆盖安装。请先卸载旧 TV 版（会清除登录状态和设置），再安装 `fn-music-tv-1.1.17.apk`。同一 Release 中的旧附件 `fn-music-tv-1.1.17-tv-debug.apk` 为旧包名历史版本，不再维护。新包名与上游「回声台」不再冲突。

### 启动与使用

1. 在 Android TV 的“应用”列表或 Leanback 启动器中打开 **飞牛音乐TV版**。
2. 启动页会显示 **飞牛音乐TV版**。
3. 首次启动需要填写 NAS 地址或 FNID、账号和密码登录；本应用不内置任何服务器或账号。
4. 登录后可用遥控器方向键移动焦点、确认键选择；搜索框输入完成并收起键盘后，按遥控器向下键即可进入下方搜索结果列表。
5. 在搜索结果中上下键浏览歌曲，确认键即可选择并播放。

## 构建 TV 版

环境要求：JDK 21、Android SDK 36（platform-36、build-tools 36.0.0）。

```sh
./gradlew :app:assembleTvDebug
```

产物位于：

```text
app/build/outputs/apk/tv/debug/fn-music-tv-1.1.17-tv-debug.apk
```

TV 版使用独立的 `tv` product flavor 和主清单，不使用小八桌面兼容清单。不要在该命令中同时传入其他车机兼容参数；构建脚本会拒绝 TV 与小八兼容参数的混用。

## 本仓库的 TV 版改动

- 独立 `tv` 构建变体：包名 `com.trimtv.music`、应用名 `飞牛音乐TV版`、启动页标题 `飞牛音乐TV版`。
- 主题模式只保留“白天 / 黑夜”手动切换，移除“跟随系统”入口；首次启动默认手动“黑夜”。
- 设置页关于区块的维护仓库地址指向本 TV 仓库。
- 底部播放栏同步车机版尺寸：高度 55dp、封面 40dp、页面底部预留 69dp。
- 修复搜索页输入完成、键盘收起后，遥控器向下无法选中歌曲的问题：
  - 键盘收起后按向下键，焦点显式进入搜索结果的首个可选条目；
  - 搜索结果仍使用原有列表滚动，方向键上下浏览，确认键播放；
  - 键盘仍显示时不拦截系统键盘的遥控导航。
- 其余界面、播放、登录和媒体库功能保持上游及其 TV 版本的行为。

## 项目结构

- `app/`：Android TV 应用、界面和 TV 构建配置
- `core/`：数据、模型、歌词和播放模块
- `baselineprofile/`：Baseline Profile 模块
- `third_party/`：内置的开源组件与第三方声明
- `gradle/`、`gradlew`、`gradlew.bat`：Gradle Wrapper
- `version.properties`：版本号配置

## 原作者与许可

- 原作者：**Tag mig hånden（QiaoKes）**
- 原作者仓库：<https://github.com/QiaoKes/fn-music-tv>
- TV 版维护：Hydra（GitHub [Freya700](https://github.com/Freya700)）

本项目沿用原项目的 [GNU General Public License v3.0](LICENSE)。分发、修改或再发布本项目时，请继续遵守 GPL-3.0，并保留原作者署名。第三方组件的授权文件位于各自的 `third_party/` 目录中。

## English attribution

This repository is an Android TV edition based on [QiaoKes/fn-music-tv](https://github.com/QiaoKes/fn-music-tv), originally created by **Tag mig hånden (QiaoKes)**. This is not the original author's official repository and does not represent the original author. The TV edition is maintained by Hydra (Freya700) and is distributed under the GNU GPL v3.0.
