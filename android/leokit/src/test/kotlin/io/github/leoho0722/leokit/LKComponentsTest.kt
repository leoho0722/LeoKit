package io.github.leoho0722.leokit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.ComposeContentTestRule
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performMouseInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.leoho0722.leokit.components.LKAvatar
import io.github.leoho0722.leokit.components.LKDialog
import io.github.leoho0722.leokit.components.LKMenu
import io.github.leoho0722.leokit.components.LKMenuItem
import io.github.leoho0722.leokit.components.LKPickerField
import io.github.leoho0722.leokit.components.LKSheet
import io.github.leoho0722.leokit.components.LKSkeleton
import io.github.leoho0722.leokit.components.LKSkeletonShape
import io.github.leoho0722.leokit.components.LKStepper
import io.github.leoho0722.leokit.components.lkAvatarInitials
import io.github.leoho0722.leokit.tokens.LKSize
import io.github.leoho0722.leokit.tokens.lkLightColorScheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** 元件的語意、尺寸與畫面測試，在 JVM 上以 Robolectric 執行。 */
@RunWith(RobolectricTestRunner::class)
public class LKComponentsTest {

    @get:Rule
    public val compose: ComposeContentTestRule = createComposeRule()

    private val colors = lkLightColorScheme()

    @Test
    public fun `圓形骨架不給寬度時維持正圓`() {
        setContent {
            Column { LKSkeleton(Modifier.testTag("circle"), LKSkeletonShape.Circle) }
        }

        compose.onNodeWithTag("circle")
            .assertWidthIsEqualTo(LKSize.avatarMd)
            .assertHeightIsEqualTo(LKSize.avatarMd)
    }

    @Test
    public fun `圓形骨架只給高度時寬度跟著高度`() {
        setContent {
            Column { LKSkeleton(Modifier.testTag("circle").height(64.dp), LKSkeletonShape.Circle) }
        }

        compose.onNodeWithTag("circle").assertWidthIsEqualTo(64.dp).assertHeightIsEqualTo(64.dp)
    }

    @Test
    public fun `圓形骨架在依內容決定寬度的父層裡維持正圓`() {
        setContent {
            Column(Modifier.width(IntrinsicSize.Max)) {
                LKSkeleton(Modifier.testTag("circle"), LKSkeletonShape.Circle)
            }
        }

        compose.onNodeWithTag("circle").assertWidthIsEqualTo(LKSize.avatarMd)
    }

    @Test
    public fun `圓形骨架以呼叫端給的寬度為準`() {
        setContent {
            Column { LKSkeleton(Modifier.testTag("circle").width(24.dp), LKSkeletonShape.Circle) }
        }

        compose.onNodeWithTag("circle").assertWidthIsEqualTo(24.dp)
    }

    @Test
    public fun `選單的單選項帶有選取語意，一般動作沒有`() {
        setContent {
            LKMenu(
                expanded = true,
                onDismissRequest = {},
                items = listOf(
                    LKMenuItem.Action(label = "日期", onSelect = {}, isChecked = true),
                    LKMenuItem.Action(label = "金額", onSelect = {}, isChecked = false),
                    LKMenuItem.Action(label = "重新整理", onSelect = {}),
                ),
            )
        }

        val isRadio = SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.RadioButton)
        compose.onNodeWithText("日期").assertIsSelected().assert(isRadio)
        compose.onNodeWithText("金額").assertIsNotSelected().assert(isRadio)
        compose.onNodeWithText("重新整理")
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.Selected))
    }

    @Test
    public fun `Stepper 到下限時只有減少鈕改用停用色`() {
        setContent {
            LKStepper(label = "數量", value = 0, onValueChange = {}, valueRange = 0..10)
        }

        val decrease = compose.onNodeWithContentDescription("減少")
        assertTrue(decrease.draws(colors.textDisabled))
        assertFalse(decrease.draws(colors.brand))
        assertTrue(compose.onNodeWithContentDescription("增加").draws(colors.brand))
    }

    @Test
    public fun `停用的 PickerField 不再以正常文字色顯示`() {
        setContent {
            Column {
                LKPickerField(label = "開始", value = "12/24", onClick = {})
                LKPickerField(label = "結束", value = "12/25", onClick = {}, enabled = false)
            }
        }

        assertTrue(compose.onNodeWithContentDescription("開始，12/24").draws(colors.textPrimary))
        assertFalse(compose.onNodeWithContentDescription("結束，12/25").draws(colors.textPrimary))
    }

    @Test
    public fun `名字只有空白的頭像退到人形字形`() {
        setContent { LKAvatar(modifier = Modifier.testTag("avatar"), name = " ") }

        assertTrue(compose.onNodeWithTag("avatar").draws(colors.textSecondary))
    }

    @Test
    public fun `頭像首字依文字系統取字，不會切壞 emoji`() {
        // 三端用同一組名字與預期值，改其中一端時另外兩端要一起改
        listOf(
            "林怡君" to "林",
            "さくら" to "さ",
            "김민준" to "김",
            "𠮷田 太郎" to "𠮷",
            "Leo Ho" to "LH",
            "Élodie Martin" to "ÉM",
            "Иван Петров" to "ИП",
            "🐱 Cat" to "🐱C",
            "ܡܪܝܡ ܝܘܣܦ" to "ܡ",
            "\u200Fمحمد علي" to "م",
            "Leo \u200EHo" to "LH",
            "محمد علي" to "م",
            "გია ბერ" to "გბ",
            "  leo\u3000ho  " to "LH",
            " " to "",
            "\u2060" to "",
        ).forEach { (name, expected) -> assertEquals(name, expected, lkAvatarInitials(name)) }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Test
    public fun `面板只有上緣是 20dp 圓角`() {
        setContent { LKSheet(title = "篩選", onDismissRequest = {}) {} }

        // 面板節點回報的位置不含位移，截圖會截錯地方；改截鋪滿同一個視窗的遮罩，再找面板的上緣
        val pixels = compose.onNodeWithContentDescription("Close sheet").captureToImage().toPixelMap()
        val top = (0 until pixels.height).first { pixels[pixels.width / 2, it] == colors.bgElevated }
        with(compose.density) {
            // 對角線上 5dp 處落在 20dp 圓角之外、14dp 圓角之內
            assertNotEquals(colors.bgElevated, pixels[5.dp.roundToPx(), top + 5.dp.roundToPx()])
            assertEquals(colors.bgElevated, pixels[7.dp.roundToPx(), top + 7.dp.roundToPx()])
            assertEquals(colors.bgElevated, pixels[1.dp.roundToPx(), pixels.height - 1.dp.roundToPx()])
        }
    }

    @Test
    public fun `對話框是 20dp 圓角`() {
        setContent {
            LKDialog(
                title = "刪除訂閱？",
                confirmLabel = "刪除",
                onConfirm = {},
                onDismissRequest = {},
                modifier = Modifier.testTag("dialog"),
            )
        }

        val dialog = compose.onNodeWithTag("dialog")
        assertNotEquals(colors.bgElevated, dialog.pixelAt(5.dp, 5.dp))
        assertEquals(colors.bgElevated, dialog.pixelAt(7.dp, 7.dp))
    }

    @Test
    public fun `PickerField 的互動底色不超出圓角`() {
        setContent { LKPickerField(label = "日期", value = "12/24", onClick = {}) }
        val field = compose.onNodeWithContentDescription("日期，12/24")
        val cornerBefore = field.pixelAt(1.dp, 1.dp)
        val insideBefore = field.pixelAt(8.dp, 8.dp)

        // 滑過與按壓共用同一個 indication，滑過的底色在 JVM 上畫得出來
        field.performMouseInput { moveTo(center) }
        compose.waitForIdle()

        assertNotEquals("滑過時應該要有底色", insideBefore, field.pixelAt(8.dp, 8.dp))
        assertEquals(cornerBefore, field.pixelAt(1.dp, 1.dp))
    }

    private fun setContent(content: @Composable () -> Unit) {
        compose.setContent { LKTheme(darkTheme = false, content = content) }
    }

    /** 距離左上角指定位置的像素顏色。 */
    private fun SemanticsNodeInteraction.pixelAt(x: Dp, y: Dp): Color {
        val pixels = captureToImage().toPixelMap()
        return with(compose.density) { pixels[x.roundToPx(), y.roundToPx()] }
    }

    /** 這個節點的畫面裡有沒有出現指定的顏色。 */
    private fun SemanticsNodeInteraction.draws(color: Color): Boolean {
        val pixels = captureToImage().toPixelMap()
        return (0 until pixels.width).any { x ->
            (0 until pixels.height).any { y -> pixels[x, y] == color }
        }
    }
}
