package io.github.leoho0722.leokit.tokens

// LeoKit — 由 tokens/generate.mjs 產生，請勿手動編輯。
// 來源：tokens/tokens.json；要改 token 請改那裡，然後執行 `node tokens/generate.mjs`。

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** 控制項高度、圖示、頭像與邊框寬度的固定尺寸，單位為 dp。 */
public object LKSize {
    /** 密集介面中的次要按鈕與 chip。低於 44 時必須靠外距把可點擊範圍補到平台最小值。 */
    public val controlHSm: Dp = 32.dp
    /** 預設按鈕與輸入框高度，同時滿足 iOS 的 44pt 最小觸控。 */
    public val controlHMd: Dp = 44.dp
    /** 主要行動按鈕、全寬 CTA、表單送出。 */
    public val controlHLg: Dp = 52.dp
    /** iOS 最小可點擊邊長（HIG）。圖示按鈕即使視覺只有 20px，命中區也要撐到這個值。 */
    public val tapMinIos: Dp = 44.dp
    /** Android 最小可點擊邊長（Material accessibility）。Android 版的圖示按鈕用這個值。 */
    public val tapMinAndroid: Dp = 48.dp
    /** 行內圖示、badge 內圖示、按鈕內的小圖示。 */
    public val iconSm: Dp = 16.dp
    /** 預設圖示尺寸：按鈕、list row leading、app bar action。 */
    public val iconMd: Dp = 20.dp
    /** tab bar 圖示、較大的 list row leading。 */
    public val iconLg: Dp = 24.dp
    /** 空狀態與功能入口的圖示。 */
    public val iconXl: Dp = 28.dp
    /** checkbox 與 radio 的方框邊長。方框本身小於觸控最小值，命中區靠整列（標籤一起）撐到 control-h-md。 */
    public val choiceSize: Dp = 20.dp
    /** 列表內的小頭像、疊加頭像群。 */
    public val avatarSm: Dp = 28.dp
    /** 預設頭像尺寸：list row leading、選單中的使用者。 */
    public val avatarMd: Dp = 36.dp
    /** 個人資料頁與卡片標頭的頭像。 */
    public val avatarLg: Dp = 48.dp
    /** 進度條與 slider 的軌道高度。填色與軌道之間需 ≥3:1，所以軌道固定用 bg-inset、填色用 brand 或 success。 */
    public val trackH: Dp = 6.dp
    /** slider 拖曳把手直徑。iOS 的原生把手 28pt、Android 20dp，行動端交給平台元件即可。 */
    public val sliderThumb: Dp = 24.dp
    /** 底部主導覽的高度（不含安全區）。iOS tab bar 為 49pt 加安全區，Android navigation bar 為 80dp — 行動端以平台值為準。 */
    public val tabbarH: Dp = 56.dp
    /** 分隔線與邊框寬度。iOS 上請用 1 physical pixel 的 divider，不要用 1pt。 */
    public val hairline: Dp = 1.dp
    /** 需要更明確的邊界：錯誤態輸入框、選取中的卡片。 */
    public val borderWStrong: Dp = 1.5.dp
    /** focus ring 線寬，搭配 border-focus。 */
    public val focusRingW: Dp = 2.dp
    /** focus ring 與元件邊緣的距離，讓 ring 不與邊框混在一起。 */
    public val focusRingOffset: Dp = 2.dp
    /** Web 長文與表單的最大寬度，維持每行 60–75 字元。 */
    public val contentMax: Dp = 720.dp
    /** Web 應用版面的最大寬度。 */
    public val layoutMax: Dp = 1120.dp
}
