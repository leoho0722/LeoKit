package io.github.leoho0722.leokit.components

/** 橫幅提示要傳達的意思，決定它的底色與文字顏色。 */
public enum class LKBannerTone {
    /** 單純說明一件事，沒有好壞。 */
    Neutral,

    /** 補充說明或使用提示。 */
    Info,

    /** 事情做完了、設定生效了。 */
    Success,

    /** 要留意的狀況，還可以繼續用。 */
    Warning,

    /** 出錯了，使用者得先處理才能繼續。 */
    Danger,
}
