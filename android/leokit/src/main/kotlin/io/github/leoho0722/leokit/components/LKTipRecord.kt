package io.github.leoho0722.leokit.components

/** 一個提示到目前為止的狀態，由呼叫端存在 DataStore 裡。 */
public data class LKTipRecord(
    /** 已經顯示過幾次。 */
    public val shown: Int = 0,
    /** 使用者是否已經按過「不再顯示」。 */
    public val isDone: Boolean = false,
)
