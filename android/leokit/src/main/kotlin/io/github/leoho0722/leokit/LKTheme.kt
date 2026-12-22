package io.github.leoho0722.leokit

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import io.github.leoho0722.leokit.tokens.LKColorScheme
import io.github.leoho0722.leokit.tokens.LKRadius
import io.github.leoho0722.leokit.tokens.LKTypography
import io.github.leoho0722.leokit.tokens.lkDarkColorScheme
import io.github.leoho0722.leokit.tokens.lkLightColorScheme

/**
 * 各級圓角，直接當成背景或外框的形狀使用。
 *
 * 數值與 iOS 相同，但 iOS 用的是轉角更柔和的連續曲線圓角。
 * 只要半徑數字不要形狀時改讀 [LKRadius]。
 */
public object LKShapes {
    /** 不做圓角：滿版圖片、貼齊邊緣的分隔區塊。 */
    public val none: Shape = RoundedCornerShape(LKRadius.radiusNone)

    /** checkbox、小標記、內嵌的程式碼片段。 */
    public val xs: Shape = RoundedCornerShape(LKRadius.radiusXs)

    /** 小尺寸按鈕、分段控制項裡的選取指示。 */
    public val sm: Shape = RoundedCornerShape(LKRadius.radiusSm)

    /** 預設圓角：按鈕、輸入框、小卡片。 */
    public val md: Shape = RoundedCornerShape(LKRadius.radiusMd)

    /** 卡片、群組列表容器、彈出選單。 */
    public val lg: Shape = RoundedCornerShape(LKRadius.radiusLg)

    /** 由下往上推出的面板與對話框的上緣、大型特色卡片。 */
    public val xl: Shape = RoundedCornerShape(LKRadius.radiusXl)

    /** 全螢幕面板的上緣，行動裝置上最大的圓角。 */
    public val xxl: Shape = RoundedCornerShape(LKRadius.radius2xl)

    /** 膠囊按鈕、filter chip、狀態標記、頭像。FAB 請用 [lg] 而不是這個。 */
    public val pill: Shape = RoundedCornerShape(percent = 50)
}

/** 目前這一層 composition 生效的語意色彩，由 [LKTheme] 放進來。 */
internal val LocalLKColors = staticCompositionLocalOf { lkLightColorScheme() }

/** 目前這一層 composition 生效的字級，由 [LKTheme] 放進來。 */
internal val LocalLKTypography = staticCompositionLocalOf { LKTypography() }

/** 在畫面裡取用 LeoKit 的 token。必須包在 [LKTheme] 內才讀得到正確的值。 */
public object LKTheme {
    /** 目前主題的語意色彩，會跟著淺色或深色自動換。 */
    public val colors: LKColorScheme
        @Composable @ReadOnlyComposable get() = LocalLKColors.current

    /** 目前主題的字級。 */
    public val typography: LKTypography
        @Composable @ReadOnlyComposable get() = LocalLKTypography.current

    /** 各級圓角。不隨主題變化，所以在 composition 之外也讀得到。 */
    public val shapes: LKShapes get() = LKShapes
}

/**
 * LeoKit 的主題容器。把它包在畫面最外層，裡面的元件才拿得到 token。
 *
 * 除了透過 [LKTheme.colors] 與 [LKTheme.typography] 提供 LeoKit token 之外，
 * 也會將完整的 48 個 Material 3 `ColorScheme` 角色與 15 個 `Typography` 角色
 * 對應並交給內層的 [MaterialTheme]，讓 App 直接使用的原生 Material 元件
 * （例如 `DatePickerDialog`）在淺色與深色模式下都能套用一致的 LeoKit 配色與字級。
 *
 * 深色與否預設跟隨系統：不要自己做主題切換器取代系統設定，
 * 只在設定頁提供「跟隨系統／淺色／深色」三選一，再把結果傳進 [darkTheme]。
 *
 * @param darkTheme 是否套用深色主題；預設跟隨系統設定
 * @param content 套用這個主題的畫面內容
 */
@Composable
public fun LKTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) lkDarkColorScheme() else lkLightColorScheme()
    val typography = LKTypography()
    CompositionLocalProvider(
        LocalLKColors provides colors,
        LocalLKTypography provides typography,
        LocalContentColor provides colors.textPrimary,
    ) {
        MaterialTheme(
            colorScheme = colors.toMaterialColorScheme(),
            typography = typography.toMaterialTypography(),
            content = content,
        )
    }
}

/**
 * 將 [LKColorScheme] 對應成完整的 Material 3 [ColorScheme]（共 48 個角色）。
 *
 * 所有角色皆明確指定為 LeoKit token，不保留任何 Material 預設值。
 * `*Fixed` 家族依 Material 3 規範在淺色與深色主題下保持固定色階，一律取自 [lkLightColorScheme]。
 *
 * 完整顏色角色對照表：
 *
 * | Material 3 角色 | LeoKit Token | 對應依據 |
 * | :- | :- | :- |
 * | `primary` | `brand` | `tokens.json` 明定對應 `primary` |
 * | `onPrimary` | `textOnBrand` | `brand` 填色上的文字與圖示 |
 * | `primaryContainer` | `brandSubtle` | 淡品牌底（如日期範圍選取底色） |
 * | `onPrimaryContainer` | `brandInk` | `brandSubtle` 上的前景文字與圖示 |
 * | `inversePrimary` | `brandOnInverse` | `bgInverse` 上的動作文字 |
 * | `secondary` | `brandInk` | 單一品牌色系統的次要強調色，與 `secondaryContainer` 同色系 |
 * | `onSecondary` | `textOnBrand` | `brandInk` 填色上的前景文字與圖示 |
 * | `secondaryContainer` | `brandSubtle` | `tokens.json` 明定對應 `secondaryContainer` |
 * | `onSecondaryContainer` | `brandInk` | `brandSubtle` 上的前景文字與圖示 |
 * | `tertiary` | `brandHover` | 第三強調色沿用品牌色階，不挪用語意狀態色 |
 * | `onTertiary` | `textOnBrand` | `brandHover` 填色上的前景文字與圖示 |
 * | `tertiaryContainer` | `bgSubtle` | 第三容器面（如 `TimePicker` AM/PM 選取底）用中性次要面 |
 * | `onTertiaryContainer` | `textPrimary` | `bgSubtle` 上的主要前景文字 |
 * | `background` | `bgCanvas` | 頁面最底層背景 |
 * | `onBackground` | `textPrimary` | `bgCanvas` 上的主要文字與圖示 |
 * | `surface` | `bgSurface` | `tokens.json` 明定對應 `surface` |
 * | `onSurface` | `textPrimary` | `tokens.json` 明定對應 `onSurface` |
 * | `surfaceVariant` | `bgSubtle` | 次要表面填色 |
 * | `onSurfaceVariant` | `textSecondary` | `tokens.json` 明定對應 `onSurfaceVariant` |
 * | `surfaceTint` | `brand` | Material 3 tonal elevation 染色基準 |
 * | `inverseSurface` | `bgInverse` | `tokens.json` 明定對應 `inverseSurface` |
 * | `inverseOnSurface` | `textOnInverse` | `bgInverse` 上的文字與圖示 |
 * | `error` | `danger` | `tokens.json` 明定對應 `error` |
 * | `onError` | `textOnDanger` | `danger` 填色上的文字與圖示 |
 * | `errorContainer` | `dangerSubtle` | 錯誤提示區塊底色 |
 * | `onErrorContainer` | `dangerInk` | `dangerSubtle` 上的錯誤文字與圖示 |
 * | `outline` | `borderControl` | 靠邊框辨識的控制項邊界（對主要表面皆達 3:1） |
 * | `outlineVariant` | `borderSubtle` | `tokens.json` 明定對應 `outlineVariant` |
 * | `scrim` | `bgScrim` | `tokens.json` 明定對應 `scrim` |
 * | `surfaceBright` | `bgElevated` | 最高亮的表面層級 |
 * | `surfaceDim` | `bgCanvas` | 較低亮度的基準背景面 |
 * | `surfaceContainerLowest` | `bgCanvas` | `tokens.json` 明定對應 `surfaceContainerLowest` |
 * | `surfaceContainerLow` | `bgSurface` | 卡片與列表容器面 |
 * | `surfaceContainer` | `bgElevated` | 浮於 `bgSurface` 之上的容器面 |
 * | `surfaceContainerHigh` | `bgSubtle` | `tokens.json` 明定對應 `surfaceContainerHigh` |
 * | `surfaceContainerHighest` | `bgSubtle` | 最高階容器面，深色下維持由暗到亮階層而不取凹陷色 `bgInset` |
 * | `primaryFixed` | `light.brandSubtle` | 跨主題固定的淡品牌底 |
 * | `primaryFixedDim` | `light.brandOnInverse` | 跨主題固定的較深品牌底 |
 * | `onPrimaryFixed` | `light.textPrimary` | `primaryFixed` 與 `primaryFixedDim` 上的高對比文字 |
 * | `onPrimaryFixedVariant` | `light.brandInk` | `primaryFixed` 與 `primaryFixedDim` 上的品牌深色文字 |
 * | `secondaryFixed` | `light.brandSubtle` | 跨主題固定的次要淡品牌底 |
 * | `secondaryFixedDim` | `light.brandOnInverse` | 跨主題固定的次要較深品牌底 |
 * | `onSecondaryFixed` | `light.textPrimary` | `secondaryFixed` 與 `secondaryFixedDim` 上的高對比文字 |
 * | `onSecondaryFixedVariant` | `light.brandInk` | `secondaryFixed` 與 `secondaryFixedDim` 上的品牌深色文字 |
 * | `tertiaryFixed` | `light.bgSubtle` | 跨主題固定的中性淡底 |
 * | `tertiaryFixedDim` | `light.bgInset` | 跨主題固定的中性較深底 |
 * | `onTertiaryFixed` | `light.textPrimary` | `tertiaryFixed` 與 `tertiaryFixedDim` 上的高對比文字 |
 * | `onTertiaryFixedVariant` | `light.textSecondary` | `tertiaryFixed` 與 `tertiaryFixedDim` 上的次要文字 |
 */
internal fun LKColorScheme.toMaterialColorScheme(): ColorScheme {
    val fixed = lkLightColorScheme()
    return ColorScheme(
        primary = brand,
        onPrimary = textOnBrand,
        primaryContainer = brandSubtle,
        onPrimaryContainer = brandInk,
        inversePrimary = brandOnInverse,
        secondary = brandInk,
        onSecondary = textOnBrand,
        secondaryContainer = brandSubtle,
        onSecondaryContainer = brandInk,
        tertiary = brandHover,
        onTertiary = textOnBrand,
        tertiaryContainer = bgSubtle,
        onTertiaryContainer = textPrimary,
        background = bgCanvas,
        onBackground = textPrimary,
        surface = bgSurface,
        onSurface = textPrimary,
        surfaceVariant = bgSubtle,
        onSurfaceVariant = textSecondary,
        surfaceTint = brand,
        inverseSurface = bgInverse,
        inverseOnSurface = textOnInverse,
        error = danger,
        onError = textOnDanger,
        errorContainer = dangerSubtle,
        onErrorContainer = dangerInk,
        outline = borderControl,
        outlineVariant = borderSubtle,
        scrim = bgScrim,
        surfaceBright = bgElevated,
        surfaceDim = bgCanvas,
        surfaceContainer = bgElevated,
        surfaceContainerHigh = bgSubtle,
        surfaceContainerHighest = bgSubtle,
        surfaceContainerLow = bgSurface,
        surfaceContainerLowest = bgCanvas,
        primaryFixed = fixed.brandSubtle,
        primaryFixedDim = fixed.brandOnInverse,
        onPrimaryFixed = fixed.textPrimary,
        onPrimaryFixedVariant = fixed.brandInk,
        secondaryFixed = fixed.brandSubtle,
        secondaryFixedDim = fixed.brandOnInverse,
        onSecondaryFixed = fixed.textPrimary,
        onSecondaryFixedVariant = fixed.brandInk,
        tertiaryFixed = fixed.bgSubtle,
        tertiaryFixedDim = fixed.bgInset,
        onTertiaryFixed = fixed.textPrimary,
        onTertiaryFixedVariant = fixed.textSecondary,
    )
}

/**
 * 依 `tokens/platform-map.json` 將 [LKTypography] 對應成 Material 3 [Typography]（共 15 個角色）。
 *
 * 完整字級角色對照表：
 *
 * | Material 3 角色 | LeoKit 字級 | 對應依據 |
 * | :- | :- | :- |
 * | `displayLarge` | `display` | `platform-map.json` 未單獨定義，沿用最大標題 `display` |
 * | `displayMedium` | `display` | `platform-map.json` 未單獨定義，沿用最大標題 `display` |
 * | `displaySmall` | `display` | `platform-map.json`：`display` 對應 `displaySmall` |
 * | `headlineLarge` | `title1` | `platform-map.json` 未單獨定義，沿用 `title1`（如 `DatePicker` 頂部日期標題） |
 * | `headlineMedium` | `title1` | `platform-map.json`：`title-1` 對應 `headlineMedium` |
 * | `headlineSmall` | `title2` | `platform-map.json`：`title-2` 對應 `headlineSmall` |
 * | `titleLarge` | `title3` | `platform-map.json`：`title-3` 對應 `titleLarge` |
 * | `titleMedium` | `headline` | `platform-map.json`：`headline` 對應 `titleMedium` |
 * | `titleSmall` | `subhead` | `platform-map.json`：`subhead` 對應 `titleSmall` |
 * | `bodyLarge` | `body` | `platform-map.json`：`body` 對應 `bodyLarge`（`body-strong` 為強調變體） |
 * | `bodyMedium` | `callout` | `platform-map.json`：`callout` 對應 `bodyMedium` |
 * | `bodySmall` | `footnote` | `platform-map.json`：`footnote` 對應 `bodySmall`（`code` 為等寬變體） |
 * | `labelLarge` | `label` | `platform-map.json`：`label` 對應 `labelLarge`（`label-lg` 為大按鈕變體） |
 * | `labelMedium` | `labelSm` | `platform-map.json` 未單獨定義，介於 `label` 與 `caption` 之間取 `labelSm` |
 * | `labelSmall` | `caption` | `platform-map.json`：`caption` 對應 `labelSmall`（`label-sm` 為半粗標籤變體） |
 */
internal fun LKTypography.toMaterialTypography(): Typography = Typography(
    displayLarge = display,
    displayMedium = display,
    displaySmall = display,
    headlineLarge = title1,
    headlineMedium = title1,
    headlineSmall = title2,
    titleLarge = title3,
    titleMedium = headline,
    titleSmall = subhead,
    bodyLarge = body,
    bodyMedium = callout,
    bodySmall = footnote,
    labelLarge = label,
    labelMedium = labelSm,
    labelSmall = caption,
)
