# PikClick 點點皮安裝說明

[English](#english)

適用 Android 8.0 以上。PikClick 沒有上架商店，安裝時 Android 會顯示未知來源警告。

## 1. 下載

1. 在手機瀏覽器開啟[最新版本](https://github.com/YihongTools/PikClick/releases/latest)。
2. 在 Assets 下載檔名為 `PikClick-v版本-release.apk` 的檔案。

### 想先確認檔案完整（選用，需要電腦）

在電腦下載 APK 與同名的 `.sha256` 檔，於 PowerShell 執行：

```powershell
Get-FileHash .\PikClick-v*-release.apk -Algorithm SHA256
```

結果和 `.sha256` 檔裡的英數字相同（不分大小寫）就是完整的檔案。**不同就不要安裝**，請重新下載。

## 2. 安裝

開啟下載的 APK，依提示允許這個來源安裝 App，再按安裝。

## 3. 允許兩項權限

開啟「點點皮」，畫面中的主要按鈕會依序帶您完成：

1. 按「啟用懸浮窗權限」，在系統設定允許 PikClick 顯示在其他應用程式上層，再返回 App。
2. 按「啟用無障礙服務」，閱讀說明後按「繼續前往設定」，在系統的無障礙設定中開啟「PikClick 點點皮」，再返回 App。

也可以從「懸浮窗」右側的「去授權」與「無障礙」右側的「去啟用」進入。

**無障礙開關打不開，並顯示受限制的設定？** Android 13 以上可能會限制自行安裝的 App。到系統的 PikClick「應用程式資訊」頁，從右上角選單選「允許受限制的設定」，再回來開啟。各品牌手機的名稱與位置可能不同。

## 4. 使用

1. 設定兩次點擊之間的秒數，0.1 到 60.0 秒，例如 `3.5`。
2. 按「顯示圓點」。App 會退到背景，圓點留在畫面上，這是正常的。
3. 把圓點拖到要點的位置，點一下圓點。App 立即執行第一次點擊並開始倒數。
4. 倒數結束時，App 在圓點**當下**的位置執行第二次點擊。倒數期間可以移動圓點或旋轉螢幕。
5. 倒數中再點一次圓點即可取消。不用時按紅色按鈕關閉圓點。

## 注意事項

- 請勿將圓點放在付款、購買、刪除、送出、授權等不可復原的按鈕上。操作結果由使用者自行確認與承擔。
- 第二次點擊前會再檢查一次權限，沒有權限就取消。想立刻停止倒數，請點圓點或關閉圓點。
- 部分手機品牌可能需要額外允許背景執行或自動啟動。
- 不是每個 Android 版本與品牌都測試過，各版本的測試範圍見 [docs/releases](docs/releases/)。

---

## English

Requires Android 8.0 or later. PikClick is not on an app store, so Android shows an unknown-source warning.

1. **Download.** Open the [latest release](https://github.com/YihongTools/PikClick/releases/latest) on your phone and download `PikClick-v<version>-release.apk` from Assets. To check the file first (optional, on a computer), run `Get-FileHash .\PikClick-v*-release.apk -Algorithm SHA256` in PowerShell and compare the result with the `.sha256` file. If they differ, do not install it.
2. **Install.** Open the APK and allow installation from that source.
3. **Grant two permissions.** In PikClick, tap **Enable overlay permission** and allow it, then return. Tap **Enable accessibility service**, read the notice, tap **Continue to settings**, and turn on PikClick.
   - If the accessibility switch is blocked as a restricted setting (Android 13 or later), open PikClick's system **App info** page, choose **Allow restricted settings** from the top-right menu, and try again. Names vary by manufacturer.
4. **Use it.** Set a delay from 0.1 to 60.0 seconds and tap **Show button**. The app moves to the background and the button stays on screen. Drag the button into place and tap it: the first tap happens at once, and the second happens at the button's position when the countdown ends. Tap the button again during the countdown to cancel.

Never place the button over payment, purchase, delete, submit, authorization, or other irreversible controls. Permissions are checked again just before the second tap; to stop a countdown at once, tap or close the button.
