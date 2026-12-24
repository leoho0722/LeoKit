package io.github.leoho0722.leokit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.constrainWidth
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
 * @param modifier 由呼叫端套在方塊上的修飾子；寬度也由這裡給。圓形只給高度時，寬度會跟著高度維持正圓；
 *   父層用 `IntrinsicSize` 決定寬度時問不到自訂的高度，請改用 `Modifier.size`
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
            .then(if (shape == LKSkeletonShape.Circle) Modifier.widthAtLeastHeight(height) else Modifier)
            .background(LKTheme.colors.bgSubtle, corner),
    )
}

/**
 * 讓寬度至少等於實際高度；呼叫端指定的寬度優先。
 *
 * 空的 Box 沒有自己的寬度，圓形不補寬度就會是 0，整塊看不見。
 *
 * @param defaultHeight 高度還沒定下來時用的值；父層用 `IntrinsicSize` 詢問寬度時就是這種情況
 * @return 補上寬度下限的修飾子
 */
private fun Modifier.widthAtLeastHeight(defaultHeight: Dp): Modifier = layout { measurable, constraints ->
    val height = if (constraints.hasFixedHeight) constraints.maxHeight else defaultHeight.roundToPx()
    val minWidth = constraints.constrainWidth(height)
    val placeable = measurable.measure(constraints.copy(minWidth = minWidth))
    // 詢問 intrinsic 寬度時，內容會忽略 minWidth 直接回報 0，所以這裡要自己補上
    layout(maxOf(placeable.width, minWidth), placeable.height) { placeable.place(0, 0) }
}
