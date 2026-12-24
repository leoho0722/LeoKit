package io.github.leoho0722.leokit.components

/** 標記要傳達的意思，決定它的底色與文字顏色。 */
public enum class LKBadgeTone {
    /** 沒有好壞之分的標記：分類、標籤。 */
    Neutral,

    /** 跟品牌有關的標記：方案名稱、推薦項目。 */
    Brand,

    /** 已完成、成功、通過。 */
    Success,

    /** 要留意但還不算出錯。 */
    Warning,

    /** 失敗、過期、被拒絕。 */
    Danger,

    /** 未讀數量，用最醒目的紅底白字。 */
    Count,
}
