package io.github.leoho0722.leokit.components

import androidx.compose.ui.graphics.vector.ImageVector

/** 主導覽裡的一個頂層區塊。 */
public data class LKTabBarItem(
    /** 區塊名稱，用名詞、四個中文字以內。 */
    public val label: String,
    /** 區塊的圖示，請用成對的實心與線條變體之一。 */
    public val icon: ImageVector,
    /** 這一區代表的值，用來比對目前選到哪一區。 */
    public val value: String,
    /** 圖示右上角的數量標記；不需要時是 null。 */
    public val badge: String? = null,
)
