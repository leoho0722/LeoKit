package io.github.leoho0722.leokit.tokens

// LeoKit — 由 tokens/generate.mjs 產生，請勿手動編輯。
// 來源：tokens/tokens.json；要改 token 請改那裡，然後執行 `node tokens/generate.mjs`。

/** 停用、按下、滑過與選取這些狀態要疊上的不透明度。 */
public object LKOpacity {
    /** 停用態整體不透明度，必須同時移除互動與 aria-disabled。 */
    public const val opacityDisabled: Float = 0.40f
    /** iOS 風格按下回饋（沒有專用 pressed 色時使用）。 */
    public const val opacityPressed: Float = 0.72f
    /** Web 與 Android 指標 hover 時疊在元件上的 text-primary 層。 */
    public const val opacityHoverLayer: Float = 0.06f
    /** 選取態疊層的 brand 不透明度：selected list row、selected chip。 */
    public const val opacitySelectedLayer: Float = 0.12f
}
