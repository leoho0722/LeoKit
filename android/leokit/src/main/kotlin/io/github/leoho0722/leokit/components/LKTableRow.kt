package io.github.leoho0722.leokit.components

/** 表格的一列：每一欄的鍵對到那一格要顯示的文字。 */
public data class LKTableRow(
    /** 鍵對應 [LKTableColumn.key]，值是那一格的文字。 */
    public val cells: Map<String, String>,
)
