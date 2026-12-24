package io.github.leoho0722.leokit

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.unit.dp
import io.github.leoho0722.leokit.components.LKAvatar
import io.github.leoho0722.leokit.components.LKMenu
import io.github.leoho0722.leokit.components.LKMenuItem
import io.github.leoho0722.leokit.components.LKPickerField
import io.github.leoho0722.leokit.components.LKSkeleton
import io.github.leoho0722.leokit.components.LKSkeletonShape
import io.github.leoho0722.leokit.components.LKStepper
import io.github.leoho0722.leokit.tokens.LKSize
import io.github.leoho0722.leokit.tokens.lkLightColorScheme
import org.junit.Assert.assertFalse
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

    private fun setContent(content: @Composable () -> Unit) {
        compose.setContent { LKTheme(darkTheme = false, content = content) }
    }

    /** 這個節點的畫面裡有沒有出現指定的顏色。 */
    private fun SemanticsNodeInteraction.draws(color: Color): Boolean {
        val pixels = captureToImage().toPixelMap()
        return (0 until pixels.width).any { x ->
            (0 until pixels.height).any { y -> pixels[x, y] == color }
        }
    }
}
