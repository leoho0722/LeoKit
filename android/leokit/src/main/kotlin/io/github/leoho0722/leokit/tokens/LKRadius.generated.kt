package io.github.leoho0722.leokit.tokens

// LeoKit — 由 tokens/generate.mjs 產生，請勿手動編輯。
// 來源：tokens/tokens.json；要改 token 請改那裡，然後執行 `node tokens/generate.mjs`。

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** 圓角半徑的刻度，名稱就是實際的 dp 數。[radiusPill] 是例外，代表兩端全圓。元件請透過 [LKShapes] 取用，它已經套上 RoundedCornerShape。 */
public object LKRadius {
    /** 滿版元素：全寬圖片、貼齊邊緣的分隔區塊。 */
    public val radius0: Dp = 0.dp
    /** checkbox、小 badge、內嵌 code。 */
    public val radius4: Dp = 4.dp
    /** 小尺寸按鈕（control-h-sm）、segmented control 內的選取指示、toast 內的動作。filter chip 用 radius-pill。 */
    public val radius6: Dp = 6.dp
    /** 預設半徑：按鈕、輸入框、小卡片。 */
    public val radius10: Dp = 10.dp
    /** 卡片、群組化列表容器、彈出選單。 */
    public val radius14: Dp = 14.dp
    /** 漸層或品牌色底的主卡，一個畫面通常只有一張。 */
    public val radius16: Dp = 16.dp
    /** bottom sheet 與 dialog 的上緣、大型特色卡片。 */
    public val radius20: Dp = 20.dp
    /** 全螢幕 sheet 上緣、行動端最大圓角。 */
    public val radius28: Dp = 28.dp
    /** 膠囊按鈕、filter chip、狀態 badge、avatar。Android FAB 請用 radius-14 而非 pill。 */
    public val radiusPill: Dp = 999.dp
}
