# 宏观看板 Android APK 自动打包工程

纯净、零广告的原生 Android WebView 套壳工程，使用 GitHub Actions 免费云端自动编译 `.apk` 安装包。

## 使用步骤（3 分钟拿到 APK）

1. 在 GitHub 上新建一个仓库（例如 `macro-tracker-apk`，公开或私有均可）。
2. 解压本压缩包，将里面的全部文件（包括 `app/`、`build.gradle`、`settings.gradle`、`gradle.properties`）上传到新仓库。
3. 在 GitHub 网页上点 **Add file → Create new file**，路径填 `.github/workflows/build-apk.yml`，把压缩包里 `.github/workflows/build-apk.yml` 的内容粘贴进去并提交（注意：GitHub 网页拖拽上传通常会忽略 `.github` 隐藏文件夹，建议手动新建这个文件）。
4. 点顶部 **Actions** → 选中 **Build Android APK** → 等待绿色对勾完成（约 2 分钟），点进这次运行记录，拉到最底部的 **Artifacts**，点击 **MacroTracker-APK** 下载解压，把 `MacroTracker-v1.0.apk` 发到手机安装即可。

## 特性说明
- 支持 JavaScript 与 `localStorage` 本地存储（周日手填参数、每日自检单勾选记录永久保留）。
- 顶部带加载进度条；网络超时时显示中文一键重试页。
- 站内页面自动在 App 内打开，点击外部链接（如 GitHub Actions 补刷页）自动调用系统浏览器打开。
- 支持手机返回键双按防误退。
- 后续你只要更新网页版 `my-macro-tracker`，App 打开即自动同步最新内容，**无需重新打包安装**。
