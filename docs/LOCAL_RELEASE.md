# 發布流程 / Release procedure

維護者從頭到尾照這份做。驗收項目在 [RELEASE_CHECKLIST.md](RELEASE_CHECKLIST.md)，測試步驟在 [ANDROID_TESTING.md](ANDROID_TESTING.md)。

*English summary: the release key stays on the maintainer's computer. The GitHub Release workflow only builds an unsigned release APK and never receives the keystore or its passwords. Build, sign, verify, and upload locally by following the commands below.*

## 1. 簽章資料

正式版私鑰只留在維護者電腦。倉庫根目錄需要兩個已被 Git 忽略的檔案：

- `release-key.jks`
- `keystore.properties`，內含 `storeFile`（相對於倉庫根目錄）、`storePassword`、`keyAlias`、`keyPassword`

請另做加密離線備份。不得提交、上傳、貼出或記錄這兩個檔案或其內容。

**私鑰或密碼遺失時停止發布。**更新既有 App 不可改用新金鑰，否則 Android 會視為不同簽署者並拒絕更新。

## 2. 準備版本

1. 在 `app/build.gradle.kts` 提高 `versionCode` 並修改 `versionName`。版本號只寫在這裡，APK 檔名會自動帶入。
2. 新增 `docs/releases/v<版本>.md`，寫變更、測試結果與未驗證的項目。
3. 完成 [ANDROID_TESTING.md](ANDROID_TESTING.md) 的測試，提交並推送。

## 3. 建置

在倉庫根目錄的 PowerShell 執行，之後的指令沿用同一個視窗：

```powershell
$version = "X.Y.Z"   # 改成這次的 versionName
$apk = ".\dist\PikClick-v$version-release.apk"
.\gradlew.bat clean testDebugUnitTest lintRelease checksumReleaseApk --stacktrace
```

產生 `dist/PikClick-v<版本>-release.apk` 與同名 `.sha256`。

缺少簽章資料時，`checksumReleaseApk` 會直接停止，不會替 `dist/` 裡的舊 APK 產生校驗碼。專案路徑含非 ASCII 字元時，中間產物在 `~/.gradle/pikclick-build/app`，`dist/` 的位置不變。

## 4. 檢查簽章

```powershell
$apksigner = Get-ChildItem "$env:LOCALAPPDATA\Android\Sdk\build-tools\*\apksigner.bat" | Sort-Object FullName -Descending | Select-Object -First 1
& $apksigner.FullName verify --verbose --print-certs $apk
Get-FileHash $apk -Algorithm SHA256
Get-Content "$apk.sha256"
```

三項都要符合：

- 第一行是 `Verifies`。
- 憑證（certificate）的 SHA-256 是 `4c6ef1cfef346c4febeea39bfe33e03b3d086dfa9b99af8653828b52417139de`。不同就是用錯金鑰，**不可發布**。
- 檔案的 SHA-256 與 `.sha256` 相同。

## 5. 標籤與上傳

1. 在這次發布的 commit 建立並推送標籤 `v<版本>`。推送 `v*` 標籤會啟動 GitHub 的 Release Build，產生未簽章 APK，只供檢查，不可當成正式版附件。
2. 建立 GitHub Release，手動上傳已簽章 APK 與 `.sha256`。

Release Build 明確傳入 `-PunsignedRelease=true`，即使執行環境改變也不會套用簽章。

## 6. 驗證已發布的檔案

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\tools\Verify-GitHubRelease.ps1 `
  -Run -Repository YihongTools/PikClick -Tag "v$version" `
  -AssetName "PikClick-v$version-release.apk" `
  -LocalApkPath $apk
```

工具每次都重新下載，比對本機、下載檔與 GitHub 記錄的 SHA-256；有 `.sha256` 附件時也一併比對。它只讀取，不會修改 Release。

| 結束碼 | 意義 |
|---|---|
| 0 | PASS，全部相符 |
| 10 | FAIL，不相符 |
| 20 | BLOCKED，網路、API 或附件有問題 |
| 21 | NOT VERIFIED，無法驗證 |

只有 0 算通過。把版本、標籤 commit、SHA-256 與結果記到 `docs/releases/v<版本>.md`。

以 GitHub Release 上驗證過的檔案為準。本機 `dist/` 裡同版本的 APK 不一定是同一份，例如 [v2.1.1](releases/v2.1.1.md)。
