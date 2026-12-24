package io.github.leoho0722.leokit.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import io.github.leoho0722.leokit.LKTheme
import io.github.leoho0722.leokit.tokens.LKSize

/** 頭像的大小。 */
public enum class LKAvatarSize {
    /** 列表與疊加群組裡的小頭像。 */
    Small,

    /** 預設大小：列表列的前導、選單裡的使用者。 */
    Medium,

    /** 個人資料頁與卡片標頭。 */
    Large,
}

/**
 * 這個大小的頭像邊長。
 *
 * @return 邊長，單位為 dp
 */
internal fun LKAvatarSize.length(): Dp = when (this) {
    LKAvatarSize.Small -> LKSize.avatarSm
    LKAvatarSize.Medium -> LKSize.avatarMd
    LKAvatarSize.Large -> LKSize.avatarLg
}

/**
 * 首字要用哪一級字。
 *
 * @return 對應的文字樣式
 */
@Composable
internal fun LKAvatarSize.textStyle(): TextStyle = when (this) {
    LKAvatarSize.Small -> LKTheme.typography.labelSm
    LKAvatarSize.Medium -> LKTheme.typography.label
    LKAvatarSize.Large -> LKTheme.typography.title3
}
