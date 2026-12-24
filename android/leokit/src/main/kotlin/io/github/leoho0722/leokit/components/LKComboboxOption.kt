package io.github.leoho0722.leokit.components

/** 可搜尋清單裡的一個選項。 */
public data class LKComboboxOption(
    /** 顯示給使用者看的文字，也是搜尋比對的對象。 */
    public val label: String,
    /** 這個選項代表的值。 */
    public val value: String,
)
