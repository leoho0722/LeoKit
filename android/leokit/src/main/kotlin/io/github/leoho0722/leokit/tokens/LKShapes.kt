package io.github.leoho0722.leokit.tokens

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape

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
