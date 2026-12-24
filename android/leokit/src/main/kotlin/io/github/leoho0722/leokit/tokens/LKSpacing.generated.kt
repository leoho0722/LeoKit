package io.github.leoho0722.leokit.tokens

// LeoKit — 由 tokens/generate.mjs 產生，請勿手動編輯。
// 來源：tokens/tokens.json；要改 token 請改那裡，然後執行 `node tokens/generate.mjs`。

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** 元件之間與元件內部的間距刻度，名稱就是實際的 dp 數。除了半階的 2，每一階都是 4 的倍數，不要自己插入中間值。 */
public object LKSpacing {
    /** 顯式歸零，用來覆蓋繼承的間距。 */
    public val spacing0: Dp = 0.dp
    /** 圖示與其標籤之間、badge 內的垂直微調。 */
    public val spacing2: Dp = 2.dp
    /** 最小間距：標題與副標題之間、緊鄰的圖示群。 */
    public val spacing4: Dp = 4.dp
    /** 按鈕內圖示與文字的間距、chip 之間、小尺寸按鈕的水平 padding 基礎。 */
    public val spacing8: Dp = 8.dp
    /** 輸入框水平 padding、list row 垂直 padding、卡片內元素間距。 */
    public val spacing12: Dp = 12.dp
    /** 預設版面邊距與卡片 padding。iOS list 的標準 leading inset 也是 16。 */
    public val spacing16: Dp = 16.dp
    /** 較寬鬆的卡片 padding、sheet 內距。 */
    public val spacing20: Dp = 20.dp
    /** 區塊之間的間距、sheet 的上下內距。 */
    public val spacing24: Dp = 24.dp
    /** 主要區段之間的分隔。 */
    public val spacing32: Dp = 32.dp
    /** 頁面標題與第一個區塊之間。 */
    public val spacing40: Dp = 40.dp
    /** 大區段分隔、空狀態的上下留白。 */
    public val spacing48: Dp = 48.dp
    /** 頁面級留白，僅用於 Web 寬版面與空狀態。 */
    public val spacing64: Dp = 64.dp
}
