package io.github.leoho0722.leokit.components

/** 按鈕在畫面上的重要程度。一個畫面最多一個 [Primary]，也最多一個 [Destructive]。 */
public enum class LKButtonVariant {
    /** 使用者下一步該做的事。 */
    Primary,

    /** 同等重要的替代動作。 */
    Secondary,

    /** 有份量但非主要：匯入、分享。 */
    Tonal,

    /** 低調動作：工具列、卡片角落。 */
    Plain,

    /** 刪除、解除連結。一定要有二次確認。 */
    Destructive,
}
