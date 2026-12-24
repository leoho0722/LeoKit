package io.github.leoho0722.leokit.components

/** 表格的一欄：它的標題、對應到哪個鍵，以及要不要靠右對齊。 */
public data class LKTableColumn(
    /** 這一欄對應 [LKTableRow.cells] 裡的哪個鍵。 */
    public val key: String,
    /** 欄位標題。 */
    public val label: String,
    /** 是否為數字欄；數字欄靠右，方便上下比較位數。 */
    public val numeric: Boolean = false,
)
