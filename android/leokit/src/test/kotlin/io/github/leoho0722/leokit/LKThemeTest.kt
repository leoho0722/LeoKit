package io.github.leoho0722.leokit

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import io.github.leoho0722.leokit.tokens.LKColorScheme
import io.github.leoho0722.leokit.tokens.LKTypography
import io.github.leoho0722.leokit.tokens.lkDarkColorScheme
import io.github.leoho0722.leokit.tokens.lkLightColorScheme
import kotlin.math.pow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * [LKTheme] 對應 Material 3 [ColorScheme] 與 [Typography] 的單元測試。
 *
 * 驗證淺色與深色主題的 48 個顏色角色與 15 個字級角色皆明確對應至 LeoKit token，
 * 且所有主要文字與背景組合皆維持設計系統承諾的 WCAG 對比度。
 */
public class LKThemeTest {

    private val lightLk = lkLightColorScheme()
    private val darkLk = lkDarkColorScheme()
    private val lightMaterial = lightLk.toMaterialColorScheme()
    private val darkMaterial = darkLk.toMaterialColorScheme()

    @Test
    public fun `淺色主題的 48 個 Material 顏色角色全部對應到 LeoKit token`() {
        assertColorSchemeMatches(lightLk, lightMaterial, lightLk)
    }

    @Test
    public fun `深色主題的 48 個 Material 顏色角色全部對應到 LeoKit token`() {
        assertColorSchemeMatches(darkLk, darkMaterial, lightLk)
    }

    @Test
    public fun `Material 顏色角色皆取自 LeoKit token 且不殘留預設紫色`() {
        val allowedTokens = lightLk.allColors() + darkLk.allColors()
        listOf("light" to lightMaterial, "dark" to darkMaterial).forEach { (theme, scheme) ->
            scheme.allRoles().forEach { (roleName, color) ->
                assertTrue(
                    "$theme 的 $roleName (${color.value}) 不屬於任何 LeoKit token",
                    color in allowedTokens,
                )
            }
        }
    }

    @Test
    public fun `Material 字級 15 個角色皆依 platform-map 對應到 LeoKit 字級`() {
        val lk = LKTypography()
        val m3 = lk.toMaterialTypography()

        assertEquals(lk.display, m3.displayLarge)
        assertEquals(lk.display, m3.displayMedium)
        assertEquals(lk.display, m3.displaySmall)
        assertEquals(lk.title1, m3.headlineLarge)
        assertEquals(lk.title1, m3.headlineMedium)
        assertEquals(lk.title2, m3.headlineSmall)
        assertEquals(lk.title3, m3.titleLarge)
        assertEquals(lk.headline, m3.titleMedium)
        assertEquals(lk.subhead, m3.titleSmall)
        assertEquals(lk.body, m3.bodyLarge)
        assertEquals(lk.callout, m3.bodyMedium)
        assertEquals(lk.footnote, m3.bodySmall)
        assertEquals(lk.label, m3.labelLarge)
        assertEquals(lk.labelSm, m3.labelMedium)
        assertEquals(lk.caption, m3.labelSmall)
    }

    @Test
    public fun `Material 顏色角色的主要組合在淺色與深色模式皆達 WCAG 對比度`() {
        val checks = listOf("light" to lightMaterial, "dark" to darkMaterial).flatMap { (theme, s) ->
            listOf(
                ThemeContrastCheck("$theme onPrimary/primary", s.onPrimary, s.primary, 4.5),
                ThemeContrastCheck("$theme onPrimaryContainer/primaryContainer", s.onPrimaryContainer, s.primaryContainer, 4.5),
                ThemeContrastCheck("$theme inversePrimary/inverseSurface", s.inversePrimary, s.inverseSurface, 4.5),
                ThemeContrastCheck("$theme onSecondary/secondary", s.onSecondary, s.secondary, 4.5),
                ThemeContrastCheck("$theme onSecondaryContainer/secondaryContainer", s.onSecondaryContainer, s.secondaryContainer, 4.5),
                ThemeContrastCheck("$theme onTertiary/tertiary", s.onTertiary, s.tertiary, 4.5),
                ThemeContrastCheck("$theme onTertiaryContainer/tertiaryContainer", s.onTertiaryContainer, s.tertiaryContainer, 4.5),
                ThemeContrastCheck("$theme onBackground/background", s.onBackground, s.background, 4.5),
                ThemeContrastCheck("$theme onSurface/surface", s.onSurface, s.surface, 4.5),
                ThemeContrastCheck("$theme onSurfaceVariant/surface", s.onSurfaceVariant, s.surface, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceVariant", s.onSurface, s.surfaceVariant, 4.5),
                ThemeContrastCheck("$theme onSurfaceVariant/surfaceVariant", s.onSurfaceVariant, s.surfaceVariant, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceContainerLowest", s.onSurface, s.surfaceContainerLowest, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceContainerLow", s.onSurface, s.surfaceContainerLow, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceContainer", s.onSurface, s.surfaceContainer, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceContainerHigh", s.onSurface, s.surfaceContainerHigh, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceContainerHighest", s.onSurface, s.surfaceContainerHighest, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceDim", s.onSurface, s.surfaceDim, 4.5),
                ThemeContrastCheck("$theme onSurface/surfaceBright", s.onSurface, s.surfaceBright, 4.5),
                ThemeContrastCheck("$theme onSurfaceVariant/surfaceContainerLowest", s.onSurfaceVariant, s.surfaceContainerLowest, 4.5),
                ThemeContrastCheck("$theme onSurfaceVariant/surfaceContainerLow", s.onSurfaceVariant, s.surfaceContainerLow, 4.5),
                ThemeContrastCheck("$theme onSurfaceVariant/surfaceContainer", s.onSurfaceVariant, s.surfaceContainer, 4.5),
                ThemeContrastCheck("$theme onSurfaceVariant/surfaceContainerHigh", s.onSurfaceVariant, s.surfaceContainerHigh, 4.5),
                ThemeContrastCheck("$theme onSurfaceVariant/surfaceContainerHighest", s.onSurfaceVariant, s.surfaceContainerHighest, 4.5),
                ThemeContrastCheck("$theme primary/surface", s.primary, s.surface, 4.5),
                ThemeContrastCheck("$theme primary/background", s.primary, s.background, 4.5),
                ThemeContrastCheck("$theme primary/surfaceContainerHigh", s.primary, s.surfaceContainerHigh, 4.5),
                ThemeContrastCheck("$theme inverseOnSurface/inverseSurface", s.inverseOnSurface, s.inverseSurface, 4.5),
                ThemeContrastCheck("$theme onError/error", s.onError, s.error, 4.5),
                ThemeContrastCheck("$theme onErrorContainer/errorContainer", s.onErrorContainer, s.errorContainer, 4.5),
                ThemeContrastCheck("$theme onPrimaryFixed/primaryFixed", s.onPrimaryFixed, s.primaryFixed, 4.5),
                ThemeContrastCheck("$theme onPrimaryFixed/primaryFixedDim", s.onPrimaryFixed, s.primaryFixedDim, 4.5),
                ThemeContrastCheck("$theme onPrimaryFixedVariant/primaryFixed", s.onPrimaryFixedVariant, s.primaryFixed, 4.5),
                ThemeContrastCheck("$theme onPrimaryFixedVariant/primaryFixedDim", s.onPrimaryFixedVariant, s.primaryFixedDim, 4.5),
                ThemeContrastCheck("$theme onSecondaryFixed/secondaryFixed", s.onSecondaryFixed, s.secondaryFixed, 4.5),
                ThemeContrastCheck("$theme onSecondaryFixed/secondaryFixedDim", s.onSecondaryFixed, s.secondaryFixedDim, 4.5),
                ThemeContrastCheck("$theme onSecondaryFixedVariant/secondaryFixed", s.onSecondaryFixedVariant, s.secondaryFixed, 4.5),
                ThemeContrastCheck("$theme onSecondaryFixedVariant/secondaryFixedDim", s.onSecondaryFixedVariant, s.secondaryFixedDim, 4.5),
                ThemeContrastCheck("$theme onTertiaryFixed/tertiaryFixed", s.onTertiaryFixed, s.tertiaryFixed, 4.5),
                ThemeContrastCheck("$theme onTertiaryFixed/tertiaryFixedDim", s.onTertiaryFixed, s.tertiaryFixedDim, 4.5),
                ThemeContrastCheck("$theme onTertiaryFixedVariant/tertiaryFixed", s.onTertiaryFixedVariant, s.tertiaryFixed, 4.5),
                ThemeContrastCheck("$theme onTertiaryFixedVariant/tertiaryFixedDim", s.onTertiaryFixedVariant, s.tertiaryFixedDim, 4.5),
                // 非文字控制項邊框：WCAG 1.4.11
                ThemeContrastCheck("$theme outline/surface", s.outline, s.surface, 3.0),
                ThemeContrastCheck("$theme outline/background", s.outline, s.background, 3.0),
                ThemeContrastCheck("$theme outline/surfaceContainerHigh", s.outline, s.surfaceContainerHigh, 3.0),
            )
        }
        checks.forEach { (name, fg, bg, min) ->
            val ratio = contrastRatio(fg, bg)
            assertTrue("$name 只有 ${"%.2f".format(ratio)}:1，需 ≥ $min", ratio >= min)
        }
    }

    private fun assertColorSchemeMatches(
        lk: LKColorScheme,
        m3: ColorScheme,
        fixed: LKColorScheme,
    ) {
        assertEquals(lk.brand, m3.primary)
        assertEquals(lk.textOnBrand, m3.onPrimary)
        assertEquals(lk.brandSubtle, m3.primaryContainer)
        assertEquals(lk.brandInk, m3.onPrimaryContainer)
        assertEquals(lk.brandOnInverse, m3.inversePrimary)
        assertEquals(lk.brandInk, m3.secondary)
        assertEquals(lk.textOnBrand, m3.onSecondary)
        assertEquals(lk.brandSubtle, m3.secondaryContainer)
        assertEquals(lk.brandInk, m3.onSecondaryContainer)
        assertEquals(lk.brandHover, m3.tertiary)
        assertEquals(lk.textOnBrand, m3.onTertiary)
        assertEquals(lk.bgSubtle, m3.tertiaryContainer)
        assertEquals(lk.textPrimary, m3.onTertiaryContainer)
        assertEquals(lk.bgCanvas, m3.background)
        assertEquals(lk.textPrimary, m3.onBackground)
        assertEquals(lk.bgSurface, m3.surface)
        assertEquals(lk.textPrimary, m3.onSurface)
        assertEquals(lk.bgSubtle, m3.surfaceVariant)
        assertEquals(lk.textSecondary, m3.onSurfaceVariant)
        assertEquals(lk.brand, m3.surfaceTint)
        assertEquals(lk.bgInverse, m3.inverseSurface)
        assertEquals(lk.textOnInverse, m3.inverseOnSurface)
        assertEquals(lk.danger, m3.error)
        assertEquals(lk.textOnDanger, m3.onError)
        assertEquals(lk.dangerSubtle, m3.errorContainer)
        assertEquals(lk.dangerInk, m3.onErrorContainer)
        assertEquals(lk.borderControl, m3.outline)
        assertEquals(lk.borderSubtle, m3.outlineVariant)
        assertEquals(lk.bgScrim, m3.scrim)
        assertEquals(lk.bgElevated, m3.surfaceBright)
        assertEquals(lk.bgCanvas, m3.surfaceDim)
        assertEquals(lk.bgElevated, m3.surfaceContainer)
        assertEquals(lk.bgSubtle, m3.surfaceContainerHigh)
        assertEquals(lk.bgSubtle, m3.surfaceContainerHighest)
        assertEquals(lk.bgSurface, m3.surfaceContainerLow)
        assertEquals(lk.bgCanvas, m3.surfaceContainerLowest)
        assertEquals(fixed.brandSubtle, m3.primaryFixed)
        assertEquals(fixed.brandOnInverse, m3.primaryFixedDim)
        assertEquals(fixed.textPrimary, m3.onPrimaryFixed)
        assertEquals(fixed.brandInk, m3.onPrimaryFixedVariant)
        assertEquals(fixed.brandSubtle, m3.secondaryFixed)
        assertEquals(fixed.brandOnInverse, m3.secondaryFixedDim)
        assertEquals(fixed.textPrimary, m3.onSecondaryFixed)
        assertEquals(fixed.brandInk, m3.onSecondaryFixedVariant)
        assertEquals(fixed.bgSubtle, m3.tertiaryFixed)
        assertEquals(fixed.bgInset, m3.tertiaryFixedDim)
        assertEquals(fixed.textPrimary, m3.onTertiaryFixed)
        assertEquals(fixed.textSecondary, m3.onTertiaryFixedVariant)
    }

    private fun LKColorScheme.allColors(): Set<Color> = setOf(
        bgCanvas, bgSurface, bgElevated, bgSubtle, bgInset, bgScrim, bgInverse,
        textPrimary, textSecondary, textTertiary, textDisabled, textOnBrand, textOnDanger, textOnInverse,
        brand, brandHover, brandPressed, brandSubtle, brandInk, brandOnInverse,
        success, successSubtle, successInk, warning, warningSubtle, warningInk,
        danger, dangerSubtle, dangerInk, textLink,
        borderSubtle, borderDefault, borderStrong, borderControl, borderFocus,
    )

    private fun ColorScheme.allRoles(): List<Pair<String, Color>> = listOf(
        "primary" to primary,
        "onPrimary" to onPrimary,
        "primaryContainer" to primaryContainer,
        "onPrimaryContainer" to onPrimaryContainer,
        "inversePrimary" to inversePrimary,
        "secondary" to secondary,
        "onSecondary" to onSecondary,
        "secondaryContainer" to secondaryContainer,
        "onSecondaryContainer" to onSecondaryContainer,
        "tertiary" to tertiary,
        "onTertiary" to onTertiary,
        "tertiaryContainer" to tertiaryContainer,
        "onTertiaryContainer" to onTertiaryContainer,
        "background" to background,
        "onBackground" to onBackground,
        "surface" to surface,
        "onSurface" to onSurface,
        "surfaceVariant" to surfaceVariant,
        "onSurfaceVariant" to onSurfaceVariant,
        "surfaceTint" to surfaceTint,
        "inverseSurface" to inverseSurface,
        "inverseOnSurface" to inverseOnSurface,
        "error" to error,
        "onError" to onError,
        "errorContainer" to errorContainer,
        "onErrorContainer" to onErrorContainer,
        "outline" to outline,
        "outlineVariant" to outlineVariant,
        "scrim" to scrim,
        "surfaceBright" to surfaceBright,
        "surfaceDim" to surfaceDim,
        "surfaceContainer" to surfaceContainer,
        "surfaceContainerHigh" to surfaceContainerHigh,
        "surfaceContainerHighest" to surfaceContainerHighest,
        "surfaceContainerLow" to surfaceContainerLow,
        "surfaceContainerLowest" to surfaceContainerLowest,
        "primaryFixed" to primaryFixed,
        "primaryFixedDim" to primaryFixedDim,
        "onPrimaryFixed" to onPrimaryFixed,
        "onPrimaryFixedVariant" to onPrimaryFixedVariant,
        "secondaryFixed" to secondaryFixed,
        "secondaryFixedDim" to secondaryFixedDim,
        "onSecondaryFixed" to onSecondaryFixed,
        "onSecondaryFixedVariant" to onSecondaryFixedVariant,
        "tertiaryFixed" to tertiaryFixed,
        "tertiaryFixedDim" to tertiaryFixedDim,
        "onTertiaryFixed" to onTertiaryFixed,
        "onTertiaryFixedVariant" to onTertiaryFixedVariant,
    )

    private fun relativeLuminance(color: Color): Double {
        fun channel(v: Float): Double {
            val c = v.toDouble()
            return if (c <= 0.03928) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(color.red) + 0.7152 * channel(color.green) + 0.0722 * channel(color.blue)
    }

    private fun contrastRatio(a: Color, b: Color): Double {
        val la = relativeLuminance(a)
        val lb = relativeLuminance(b)
        val hi = maxOf(la, lb)
        val lo = minOf(la, lb)
        return (hi + 0.05) / (lo + 0.05)
    }
}

private data class ThemeContrastCheck(
    val name: String,
    val fg: Color,
    val bg: Color,
    val min: Double,
)
