package io.github.leoho0722.leokit.components

import androidx.compose.ui.graphics.vector.ImageVector

/** 選單裡的一個項目：動作、分隔線，或一組項目的小標題。 */
public sealed interface LKMenuItem {

    /** 一個可以選的動作。 */
    public data class Action(
        /** 動作的文字，用動詞開頭。 */
        public val label: String,
        /** 選了之後要做的事。 */
        public val onSelect: () -> Unit,
        /** 文字前面的圖示；不放圖示時是 null。 */
        public val icon: ImageVector? = null,
        /** 有值時這一項是單選項，選中會在尾端打勾；不是單選項時是 null。 */
        public val isChecked: Boolean? = null,
        /** 是否為破壞性動作，文字與圖示會轉成 danger 色。 */
        public val isDanger: Boolean = false,
        /** 這一項目前是否可以選。 */
        public val isEnabled: Boolean = true,
    ) : LKMenuItem

    /** 一條分隔線，用來把不同性質的動作分開。 */
    public data object Separator : LKMenuItem

    /** 一組項目的小標題。 */
    public data class Group(
        /** 這一組在說什麼。 */
        public val title: String,
    ) : LKMenuItem
}
