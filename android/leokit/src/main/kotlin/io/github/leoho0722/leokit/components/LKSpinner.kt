package io.github.leoho0722.leokit.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import io.github.leoho0722.leokit.LKTheme
import io.github.leoho0722.leokit.tokens.LKSize

/**
 * 轉圈圈。
 *
 * 只用在小範圍或按鈕內；整頁載入請用 [LKSkeleton]。
 *
 * @param contentDescription 說明在載入什麼，唸給螢幕閱讀器聽
 * @param modifier 由呼叫端套在圈圈上的修飾子
 */
@Composable
public fun LKSpinner(
    contentDescription: String = "載入中",
    modifier: Modifier = Modifier,
) {
    CircularProgressIndicator(
        modifier = modifier
            .size(LKSize.iconLg)
            .semantics { this.contentDescription = contentDescription },
        color = LKTheme.colors.brand,
        trackColor = LKTheme.colors.bgInset,
    )
}
