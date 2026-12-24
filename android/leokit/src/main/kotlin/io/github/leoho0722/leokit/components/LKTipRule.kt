package io.github.leoho0722.leokit.components

/**
 * 一個提示的顯示規則。
 *
 * 三端的欄位刻意保持一致（iOS 交給 TipKit、Web 存 localStorage），
 * 這樣「哪些提示、什麼時候出現」可以寫成一份跨平台的清單。
 */
public data class LKTipRule(
    /** 這個提示的識別碼，跨平台共用同一個字串。 */
    public val id: String,
    /** 最多顯示幾次。 */
    public val maxDisplays: Int = 1,
)
