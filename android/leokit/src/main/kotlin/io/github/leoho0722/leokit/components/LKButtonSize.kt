package io.github.leoho0722.leokit.components

/** 按鈕的大小。[Medium] 高 44dp，同時滿足 Apple 與 Material 的最小可點範圍。 */
public enum class LKButtonSize {
    /** 擠在一起的版面裡的次要按鈕；不到 48dp，要靠周圍留白把可點範圍補足。 */
    Small,

    /** 預設大小，高 44dp。 */
    Medium,

    /** 主要行動按鈕、整列寬的按鈕、表單的送出。 */
    Large,
}
