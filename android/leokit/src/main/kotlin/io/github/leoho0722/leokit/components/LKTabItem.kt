package io.github.leoho0722.leokit.components

import androidx.compose.ui.graphics.vector.ImageVector

/** 頂部 tab 列裡的一個 tab。 */
public data class LKTabItem(
    /** tab 上的文字，用名詞。 */
    public val label: String,
    /** 這個 tab 代表的值，用來比對目前選到哪一個。 */
    public val value: String,
    /** 文字前面的圖示；不放圖示時是 null。 */
    public val icon: ImageVector? = null,
    /** 尾端的數量標記；不需要時是 null。 */
    public val badge: String? = null,
)
