package io.github.leoho0722.leokit.components

/**
 * 卡片看起來浮起多高。
 *
 * 深色主題不用陰影表達高低，改用 bgElevated 那一階較亮的底色，所以深色下請用 [Flat]。
 */
public enum class LKCardElevation {
    /** 貼平在背景上，不畫陰影。 */
    Flat,

    /** 預設：貼著背景但有一點陰影。 */
    Resting,

    /** 明顯浮在其他內容之上，用於被拉出來強調的卡片。 */
    Raised,
}
