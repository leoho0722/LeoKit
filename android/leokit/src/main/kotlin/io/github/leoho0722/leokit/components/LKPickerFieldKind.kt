package io.github.leoho0722.leokit.components

/** 這個欄位會打開哪一種原生選擇器，決定它前面畫什麼圖示。 */
public enum class LKPickerFieldKind {
    /** 從一份清單裡選一個。 */
    Options,

    /** 選一個日期。 */
    Date,

    /** 選一個時間。 */
    Time,
}
