<div align="center">
  <img src="docs/images/pikclick-banner.png" alt="PikClick — Simple timed taps. Right where you need them." width="100%">

  <p><strong>一個簡單、透明、由你控制的 Android 延遲雙擊工具。<br>A simple, transparent, user-controlled timed double-tap utility for Android.</strong></p>

  <p>
    <a href="https://github.com/YihongTools/PikClick/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/YihongTools/PikClick?style=flat-square"></a>
    <img alt="Android 8+" src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white">
    <a href="https://github.com/YihongTools/PikClick/actions"><img alt="Android CI" src="https://img.shields.io/github/actions/workflow/status/YihongTools/PikClick/android.yml?style=flat-square&label=build"></a>
  </p>

  <p><a href="#繁體中文">繁體中文</a> · <a href="#english">English</a> · <a href="https://github.com/YihongTools/PikClick/releases">Releases</a> · <a href="docs/PRIVACY_AND_RELEASE.md">Privacy</a></p>
</div>

---

## 繁體中文

### PikClick 是什麼？

PikClick（點點皮）讓你把懸浮圓點拖到指定位置，點一下後立即執行第一次點擊，等待 0.1–60.0 秒，再於第二次點擊當下的圓點中心執行。倒數期間可移動圓點或旋轉螢幕以選擇新位置。每一組操作都必須由使用者主動觸發；App 不會讀取畫面文字，也不需要網路權限。

> [!WARNING]
> 請勿將圓點放在付款、購買、刪除、送出或授權等不可復原的按鈕上。點擊結果由使用者自行確認與承擔。

### 功能特色

- **精準定位**：自由拖曳懸浮圓點，位置會保存在裝置本機。
- **可調延遲**：支援 0.1–60.0 秒，預設 3.5 秒。
- **清楚狀態**：圓點直接顯示倒數、完成與失敗；取消時跳出提示並回到「開始」。
- **可隨時取消**：倒數中再次點擊圓點即可取消，舊 callback 不會干擾新流程。
- **每次採用當下位置**：第二次點擊會重新讀取圓點中心，並再次檢查權限，沒有權限就取消。
- **隱私優先**：無網路權限、無廣告 SDK、無分析 SDK；設定只存在 App 私有空間。
- **依系統語系顯示**：內建繁體中文與英文介面；其他語系顯示繁體中文。
- **最低 Android 8.0**：支援 API 26 以上裝置。

### 使用畫面

| 主畫面 | 懸浮圓點與倒數 |
|:---:|:---:|
| <img src="docs/images/pikclick-main-screen-v2.1.3.png" alt="PikClick v2.1.3 冰藍白主畫面" width="360"> | <img src="docs/images/pikclick-floating-countdown.jpg" alt="PikClick 懸浮圓點顯示三秒倒數" width="360"> |
| 權限狀態、延遲秒數與「顯示圓點」入口 | 懸浮圓點顯示剩餘倒數，可使用紅色按鈕關閉（較早版本的畫面，現在會顯示到小數第一位） |

### 安裝方式

從[最新版本](https://github.com/YihongTools/PikClick/releases/latest)下載 APK，再照 [INSTALL.md](INSTALL.md) 的步驟安裝與授權。

### 從原始碼建置

需求：JDK 17、Android SDK 35。Gradle Wrapper 會固定使用 Gradle 8.7。

```bash
./gradlew testDebugUnitTest assembleDebug
./gradlew connectedDebugAndroidTest  # requires an emulator or device
```

正式版的簽章、建置、驗證與上傳見 [docs/LOCAL_RELEASE.md](docs/LOCAL_RELEASE.md)。行為規則見 [docs/BEHAVIOR_SPEC.md](docs/BEHAVIOR_SPEC.md)，測試方法見 [docs/ANDROID_TESTING.md](docs/ANDROID_TESTING.md)。

### 待完成

- [ ] 補齊 Android 8／11／13／15 真機測試矩陣
- [ ] 完成實體裝置的旋轉、撤權、程序終止與品牌省電驗收
- [ ] 建立公開隱私政策頁面，包含聯絡方式與日期
- [ ] 評估是否上架 Google Play

### 參與貢獻

歡迎透過 [Issues](https://github.com/YihongTools/PikClick/issues) 回報可重現問題，或提交 Pull Request。送出前請執行測試並附上裝置型號、Android 版本、重現步驟及預期／實際結果。

### 授權

PikClick 採用 [MIT License](LICENSE)。

---

## English

### What is PikClick?

PikClick is an Android utility that places a draggable floating button over other apps. Tap it once to perform the first tap immediately, wait 0.1–60.0 seconds, and perform the second tap at the button center at that moment. You may move the button or rotate the screen during the countdown to choose a new position. Every sequence requires an explicit user action. PikClick does not read on-screen text and does not request network access.

> [!WARNING]
> Never place the button over payment, purchase, delete, submit, authorization, or other irreversible controls. You are responsible for verifying the result of every tap.

### Features

- **Precise placement** — drag the floating button anywhere; its position is stored locally.
- **Adjustable delay** — choose 0.1–60.0 seconds; the default is 3.5 seconds.
- **Visible state** — countdown, completion, and failure are shown on the button; cancelling shows a message and returns the button to its start state.
- **Safe cancellation** — tap again during a countdown to cancel; stale callbacks cannot affect a new sequence.
- **Current position per tap** — the second tap re-reads the button center and checks permissions again; without them it is cancelled.
- **Privacy first** — no network permission, ads, or analytics; preferences remain in app-private storage.
- **System-language UI** — includes Traditional Chinese and English; other languages fall back to Traditional Chinese.
- **Android 8.0+** — supports API level 26 and later.

### Screenshots

| Main screen | Floating button and countdown |
|:---:|:---:|
| <img src="docs/images/pikclick-main-screen-v2.1.3-en.png" alt="PikClick v2.1.3 English main screen with permission status and show button" width="360"> | <img src="docs/images/pikclick-floating-countdown.jpg" alt="PikClick floating button showing a three-second countdown" width="360"> |
| Permission status, delay input, and the show-button action | Floating countdown with a red close button (earlier version; the countdown now shows one decimal place) |

### Installation

Download the APK from the [latest release](https://github.com/YihongTools/PikClick/releases/latest), then follow [INSTALL.md](INSTALL.md#english) to install it and grant permissions.

### Build from source

Requirements: JDK 17 and Android SDK 35. The wrapper pins Gradle 8.7.

```bash
./gradlew testDebugUnitTest assembleDebug
./gradlew connectedDebugAndroidTest  # requires an emulator or device
```

See [docs/LOCAL_RELEASE.md](docs/LOCAL_RELEASE.md) for signing and releasing, [docs/BEHAVIOR_SPEC.md](docs/BEHAVIOR_SPEC.md) for behavior rules, and [docs/ANDROID_TESTING.md](docs/ANDROID_TESTING.md) for the test matrix.

### Open items

- [ ] Complete the Android 8/11/13/15 physical-device matrix
- [ ] Complete physical-device rotation, permission-revocation, process-death, and vendor battery-management tests
- [ ] Publish a privacy-policy page with contact details and a date
- [ ] Decide whether to publish on Google Play

### Contributing

Reproducible bug reports and pull requests are welcome through [GitHub Issues](https://github.com/YihongTools/PikClick/issues). Include the device model, Android version, reproduction steps, expected behavior, and actual behavior. Run the test suite before opening a pull request.

### License

PikClick is available under the [MIT License](LICENSE).

---

<div align="center">
  <sub>Built with care for deliberate, user-controlled interactions.</sub>
</div>
