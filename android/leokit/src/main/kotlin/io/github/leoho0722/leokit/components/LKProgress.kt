package io.github.leoho0722.leokit.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import io.github.leoho0722.leokit.LKTheme
import io.github.leoho0722.leokit.tokens.LKSize

/**
 * 一條進度軌道。
 *
 * 用 Material 的 `LinearProgressIndicator`。知道進度就給 [value]，
 * 不知道還要多久就傳 null，它會變成不確定狀態。
 * 進度只能往前，不要倒退；會倒退的數字用文字表達。
 * 整頁載入請用 [LKSkeleton]，不要用一條進度條代表整個畫面。
 *
 * @param contentDescription 說明在進行什麼，唸給螢幕閱讀器聽
 * @param modifier 由呼叫端套在軌道上的修飾子
 * @param value 目前進度，範圍 0 到 1；不知道還要多久時傳 null
 * @param successTone 是否為成功語氣，用於已完成的額度或用量
 */
@Composable
public fun LKProgress(
    contentDescription: String,
    modifier: Modifier = Modifier,
    value: Float? = null,
    successTone: Boolean = false,
) {
    val colors = LKTheme.colors
    val bar = if (successTone) colors.success else colors.brand
    val shared = modifier
        .fillMaxWidth()
        .height(LKSize.trackH)
        .semantics { this.contentDescription = contentDescription }

    if (value == null) {
        LinearProgressIndicator(
            modifier = shared,
            color = bar,
            trackColor = colors.bgInset,
        )
        return
    }
    LinearProgressIndicator(
        progress = { value.coerceIn(0f, 1f) },
        modifier = shared,
        color = bar,
        trackColor = colors.bgInset,
    )
}
