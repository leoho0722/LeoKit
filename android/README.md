# LeoKit：Android

## 安裝

Android 套件發佈在 Maven Central，不需任何憑證，加入 `mavenCentral()` 即可取得：

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

// app/build.gradle.kts
dependencies {
    implementation("io.github.leoho0722:leokit:0.2.0")
}
```

## 用法

```kotlin
LKTheme {
    LKListRow(
        title = "Netflix 標準方案",
        subtitle = "每月 3 日扣款",
        value = "NT$ 390",
        showChevron = true,
        onClick = { },
    )

    LKButton(label = "新增訂閱", onClick = { })

    LKBanner(
        message = "付款卡片已過期，下次扣款也會失敗。",
        title = "Netflix 扣款失敗",
        tone = LKBannerTone.Danger,
        icon = LKIcons.Alert,
    ) {
        LKButton(label = "更新付款方式", onClick = { }, variant = LKButtonVariant.Plain, size = LKButtonSize.Small)
    }
}
```

`LKTheme.colors` / `.typography` / `.shapes` 取得 token。深色與否預設跟隨系統。

`LKTheme` 同時會把 48 個 Material 3 `ColorScheme` 角色與 15 個 `Typography` 角色對應後交給內層的 `MaterialTheme`，讓 App 直接使用的原生 Material 元件（例如 `DatePickerDialog`）在淺色與深色模式下皆套用 LeoKit 主題。完整對照表見 `leokit/src/main/kotlin/io/github/leoho0722/leokit/LKTheme.kt` 的 KDoc 註解。

## 注意

- **AGP 9 內建 Kotlin 支援**，所以不要再套用 `org.jetbrains.kotlin.android`，套了會直接失敗。
- `explicitApi` 的旗標是透過 `freeCompilerArgs` 加的，會一併套用到測試原始碼，因此測試裡的宣告也要寫出 `public`。
- 測試用中文的 backtick 函式名稱，locale 必須是 UTF-8（`LANG=C.UTF-8`），
  否則 Kotlin 編譯器寫不出含中文的 class 檔名。

## 編譯與本機發佈驗證

```bash
LANG=C.UTF-8 ./gradlew :leokit:assembleRelease :leokit:test --no-daemon

# 發佈到本機暫存 Maven 目錄，檢查 AAR、sources、javadoc 與 POM 產物
LANG=C.UTF-8 ./gradlew :leokit:publishAllPublicationsToLocalStagingRepository \
  -PlocalStagingDir=/tmp/leokit-maven-staging --no-daemon
```

## 發佈到 Maven Central

使用 `com.vanniktech.maven.publish` 透過 Sonatype Central Portal API 發佈（參考 [Maven Central 官方需求](https://central.sonatype.org/publish/requirements/)、[Central Portal Gradle 發佈說明](https://central.sonatype.org/publish/publish-portal-gradle/) 與 [Vanniktech 外掛文件](https://vanniktech.github.io/gradle-maven-publish-plugin/central/)）。

CI（`.github/workflows/publish.yml`）在推上 `vX.Y.Z` tag 時執行 `./gradlew :leokit:publishToMavenCentral -PrequireSigning=true --no-daemon`，並讀取下列 GitHub Actions secrets：

- `MAVEN_CENTRAL_USERNAME`：Central Portal User Token 的使用者名稱
- `MAVEN_CENTRAL_PASSWORD`：Central Portal User Token 的密碼
- `SIGNING_IN_MEMORY_KEY`：ASCII Armored 格式的 GPG 私鑰內容
- `SIGNING_IN_MEMORY_KEY_ID`：GPG 金鑰 ID（最後 8 碼）
- `SIGNING_IN_MEMORY_KEY_PASSWORD`：GPG 私鑰密碼
