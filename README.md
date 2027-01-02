# LeoKit

一份語意 token 來源，三種原生實作。

LeoKit 不追求 iOS、Android、Web 三端長得一模一樣，而是讓三端看起來出自同一個人之手、
用起來卻各自符合平台慣例。設計系統的完整說明（品牌書、跨平台指引、每個元件的使用規則）
在 Design System artifact 裡；這個 repo 是它的三份實作。

```text
LeoKit/
├── Package.swift          Swift Package 的 manifest（SwiftPM 規定要在根目錄）
├── tokens/                唯一真實來源與產生器
│   ├── tokens.json        設計 token，與 Design System artifact 同步
│   ├── platform-map.json  字級對 iOS / Android 原生字級的對應
│   └── generate.mjs       產生三端的 token 檔
├── ios/                   SwiftUI
├── android/               Compose + Material 3
├── web/                   npm 套件，無框架依賴的 DOM 工廠
└── .devcontainer/         Node + JDK + Android SDK + Swift 的開發容器
```

## Token 怎麼流動

`tokens/tokens.json` 是唯一真實來源。`node tokens/generate.mjs` 會產生：

| 產出 | 內容 |
| --- | --- |
| `ios/Sources/LeoKit/Tokens/LK<型別>.generated.swift` | 一型別一檔：`LKColorValues`（原始值）、`LKColor`、`LKSpacing`、`LKRadius`、`LKSize`、`LKOpacity`、`LKFont` |
| `android/.../tokens/LK<型別>.generated.kt` | 與 iOS 相同，一型別一檔：`LKColorScheme`（含淺色／深色 scheme）、`LKSpacing`、`LKRadius`、`LKSize`、`LKOpacity`、`LKTypography` |
| `web/src/tokens.generated.css` | CSS 自訂屬性與字級 class |
| `web/src/tokens.generated.ts` | 型別化的 token 物件 |

產生器是確定性的：同樣的輸入永遠產生同樣的位元組，所以 CI 用 `git status`
檢查有沒有人改了 token 卻忘了重跑。**不要手動編輯任何 `*.generated.*`。**

字級的平台對應（`body` 在 iOS 是 `.body`、在 Android 是 `bodyLarge`）放在
`tokens/platform-map.json`，這樣 `tokens.json` 可以與 artifact 保持逐位元組同步、不加欄位。

## 範圍

三個套件都實作了完整的 token 層，以及設計系統定義的全部元件：

AppBar、Avatar、Badge、Banner、Button、Card、Checkbox、Chip、Combobox、Dialog、
EmptyState、ListRow、Menu、PickerField、Progress、Radio、SegmentedControl、Sheet、
Slider、Stepper、TabBar、Table、Tabs、TextField、Tip、Toast、Toggle。

另外還有輔助元件：Skeleton (三端)、Spinner 與 ChoiceGroup (Android、Web)、List (Web)。

元件語意與名稱三端一致，實作各自原生：原生已有對等元件的一律薄包裝，不自繪。
所以同一個元件在三端的形狀可能不同，這是刻意的：

| 元件 | iOS | Android | Web |
| --- | --- | --- | --- |
| Toggle | 系統 `Toggle` | `Switch` | `.lk-toggle`（`role="switch"`） |
| SegmentedControl | `Picker(.segmented)` | `SingleChoiceSegmentedButtonRow` | `.lk-seg` |
| Dialog | `lkConfirmation()` 包 `.alert` | `AlertDialog` | `.lk-dialog` |
| AppBar | `lkAppBar()` 修飾子，列由 `NavigationStack` 提供 | `TopAppBar` | `.lk-appbar` |
| Toast | 自繪 overlay | `LKToastHost` 包 `SnackbarHost` | `.lk-toast` |
| Tip | `lkTipAppearance()`，規則交給 TipKit | 自繪 + `lkTipShouldShow()` | `tipShouldShow()` |
| Combobox | `.searchable` 全螢幕清單 | 展開的 `SearchBar` | 下拉面板 |
| Radio | 列尾打勾（iOS 原生形狀） | `RadioButton` | 圓圈 |

Tip 的規則欄位（`id`、`maxDisplays`）三端刻意一致，這樣「哪些提示、什麼時候出現」
可以寫成一份跨平台的清單；狀態各自存 TipKit、DataStore 與 `localStorage`。

兩個刻意的相依決定：Android 的 `LKAvatar` 用圖片插槽而不是內建圖片載入器
（由 App 傳入自己的 Coil 或 Glide），`LKTip` 的狀態也交給 App 的 DataStore。
函式庫不替使用者選這兩個相依。

## 開發

一律在開發容器內編譯與測試：

```bash
# VS Code：Reopen in Container
(cd web && npm run build && npm test)
(cd android && ./gradlew :leokit:assembleRelease :leokit:test)
swift package describe          # iOS：只驗證 manifest
```

**iOS 的套件無法在 Linux 容器內編譯**：它用 SwiftUI，而 Linux 上沒有 SwiftUI。
容器內能做的是 `swift package describe`（驗證 manifest 與來源路徑）與 `swiftc -parse`（語法檢查）；
真正的 build 與測試要在 macOS + Xcode，CI 裡跑在 `macos-26` runner 上。
在 Mac 上要用 `xcodebuild` 指定 iOS destination，不能用 `swift build`（理由見 `ios/README.md`）。

## 安裝

| 平台 | 需求 |
| --- | --- |
| iOS | 26.0 以上 |
| Android | minSdk 31、JDK 17 |
| Web | ES2020、Node 26 以上 |

### Swift Package

```swift
.package(url: "https://github.com/leoho0722/LeoKit.git", .upToNextMinor(from: "0.3.1"))
```

1.0 之前，次版本可能有破壞性變更。`from:` 會自動升到任何 0.x 版，所以這裡用 `.upToNextMinor(from:)`。

### Android

套件發佈在 Maven Central，不需要任何存取憑證：

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

// build.gradle.kts
implementation("io.github.leoho0722:leokit:0.3.1")
```

### Web

GitHub Packages 的 npm 套件要登入才能安裝，先在 `~/.npmrc` 設定有 `read:packages` 權限的
personal access token (classic)，不要把它寫進專案的 `.npmrc`：

```text
//npm.pkg.github.com/:_authToken=<你的 token>
```

```bash
echo "@leoho0722:registry=https://npm.pkg.github.com" >> .npmrc
npm install @leoho0722/leokit
```

## 從 0.2.0 升級到 0.3.0

0.3.0 有下列破壞性變更，舊名稱沒有保留別名。

圓角 token 改用數值命名，數值本身不變：

| 舊 | 新 |
| --- | --- |
| `radius-none` | `radius-0` |
| `radius-xs` | `radius-4` |
| `radius-sm` | `radius-6` |
| `radius-md` | `radius-10` |
| `radius-lg` | `radius-14` |
| `radius-xl` | `radius-20` |
| `radius-2xl` | `radius-28` |

`radius-pill` 與 `LKShape`／`LKShapes` 的名稱（`sm`、`md` 等）不變。

- **iOS**：`LKRadius` 的成員跟著改名，例如 `radiusMd` → `radius10`。
- **Android**：`LKRadius` 的成員同樣改名；`LKShapes` 的 import 改成 `io.github.leoho0722.leokit.tokens.LKShapes`。用 0.2.0 編譯的函式庫要重新編譯，因為 `LKSpinner`、`LKSkeleton` 所在的 JVM 類別也換了。
- **Web**：CSS 變數與 `lkTokens.radius` 的 key 都要改。CSS 裡殘留的 `var(--radius-md)` **不會報錯，只會讓圓角消失**，升級時請搜尋 `--radius-` 逐一確認。

下列元件的外觀也有修正，有做截圖測試的 App 需要更新基準圖：

- **Android**：`LKDialog` 圓角由 14 改為 20；`LKSheet` 只保留上緣圓角；`LKSkeleton` 的圓形不給寬度時維持正圓，載入中的版面可能因此改變；`LKPickerField` 與 `LKStepper` 的停用狀態會變淡；`LKAvatar` 的名字只有空白時顯示人形圖示。
- **三端的頭像首字**：iOS 與 Android 的非中日韓名字改取兩個詞的首字母（`Élodie Martin` 由「É」改為「ÉM」），阿拉伯文等連寫文字維持一個字；Web 的連寫文字由兩個字母改為一個，喬治亞文不再轉大寫。Android 與 Web 不再切壞 emoji，Web 的名字只有空白時顯示人形圖示。
- **Web**：骨架方塊圓角由 6 改為 4，圓形骨架由 40 改為 36，與預設頭像同大。

## 發佈

打上 `vX.Y.Z` 的 tag，`publish` workflow 會：把 npm 套件發到 GitHub Packages、
把 Android AAR（含 sources 與 javadoc 產物及 GPG 簽章）發到 Maven Central (Central Portal)、
並為 Swift Package 建立 GitHub Release。
workflow 會檢查 tag 與 `web/package.json`、`android/gradle.properties` 的版本一致，不一致就中止。

## 授權

MIT，見 [LICENSE](LICENSE)。
