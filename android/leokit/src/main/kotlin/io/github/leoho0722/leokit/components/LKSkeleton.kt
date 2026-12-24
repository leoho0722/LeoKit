package io.github.leoho0722.leokit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.leoho0722.leokit.LKTheme
import io.github.leoho0722.leokit.tokens.LKShapes
import io.github.leoho0722.leokit.tokens.LKSize
import io.github.leoho0722.leokit.tokens.LKSpacing

/**
 * 內容還沒來時的佔位方塊。
 *
 * 純色不掃光：掃光動畫會把注意力吸引到還沒有內容的地方。
 * 只在第一次載入時用，重新整理請保留舊內容。
 * 佔位方塊本身對螢幕閱讀器沒有意義，載入狀態請由外層說明。
 *
 * @param modifier 由呼叫端套在方塊上的修飾子；寬度也由這裡給
 * @param shape 佔位方塊的形狀，對應它要頂替的內容
 */
@Composable
public fun LKSkeleton(
    modifier: Modifier = Modifier,
    shape: LKSkeletonShape = LKSkeletonShape.Line,
) {
    val corner = when (shape) {
        LKSkeletonShape.Line, LKSkeletonShape.Title -> LKShapes.xs
        LKSkeletonShape.Circle -> LKShapes.pill
    }
    val height = when (shape) {
        LKSkeletonShape.Line -> LKSpacing.spacing12
        LKSkeletonShape.Title -> LKSpacing.spacing20
        LKSkeletonShape.Circle -> LKSize.avatarMd
    }

    Box(
        modifier = modifier
            .height(height)
            .background(LKTheme.colors.bgSubtle, corner),
    )
}
