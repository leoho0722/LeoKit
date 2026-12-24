package io.github.leoho0722.leokit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import io.github.leoho0722.leokit.LKTheme
import io.github.leoho0722.leokit.tokens.LKShapes
import java.text.BreakIterator
import java.util.Locale

/**
 * 代表一個人或一個服務的小圖。
 *
 * 退階順序是 [image]、[name] 的首字、人形字形。
 * 這個函式庫刻意不相依任何圖片載入器，所以 [image] 是一個插槽：
 * 由 App 傳入自己用的 Coil 或 Glide，載入失敗的退階也由 App 在那裡處理。
 * 圓形代表人、方形代表服務或品牌，這個形狀差異是語意不是裝飾。
 * 不要用名字去 hash 出隨機底色，那會產生大量沒驗證過對比的組合。
 *
 * @param modifier 由呼叫端套在整個頭像上的修飾子
 * @param name 完整名稱。沒有 [image] 時取首字，同時當作無障礙標籤
 * @param size 頭像的大小
 * @param square 是否用方形，代表服務或品牌
 * @param brandTone 是否用品牌色底，用於服務或方案
 * @param decorative 旁邊已經有名字文字時設為 true，對螢幕閱讀器隱藏
 * @param image 圖片插槽；傳 null 就退到首字或字形
 */
@Composable
public fun LKAvatar(
    modifier: Modifier = Modifier,
    name: String? = null,
    size: LKAvatarSize = LKAvatarSize.Medium,
    square: Boolean = false,
    brandTone: Boolean = false,
    decorative: Boolean = false,
    image: (@Composable () -> Unit)? = null,
) {
    val colors = LKTheme.colors
    val container = if (brandTone) colors.brandSubtle else colors.bgSubtle
    val content = if (brandTone) colors.brandInk else colors.textSecondary
    val shape = if (square) LKShapes.sm else CircleShape
    // 只有空白或隱形字元的名字取不出首字，視同沒有名字才會退到人形字形
    val label = name.orEmpty().dropLeadingInvisibles().trim()

    Box(
        modifier = modifier
            .size(size.length())
            .clip(shape)
            .background(container)
            .then(
                if (decorative || label.isEmpty()) {
                    Modifier.clearAndSetSemantics { }
                } else {
                    Modifier.semantics { contentDescription = label }
                }
            ),
        contentAlignment = Alignment.Center,
    ) {
        when {
            image != null -> image()

            !label.isEmpty() -> Text(
                text = lkAvatarInitials(label),
                style = size.textStyle(),
                color = content,
            )

            else -> Icon(
                imageVector = LKIcons.User,
                contentDescription = null,
                tint = content,
                modifier = Modifier.size(size.length() * LKAvatarDefaults.GLYPH_RATIO),
            )
        }
    }
}

/**
 * 從完整名稱取出要顯示的首字。
 *
 * @param name 完整名稱
 * @return 中日韓與連寫文字取第一個字，其他文字取前兩個詞的首字母大寫
 */
internal fun lkAvatarInitials(name: String): String {
    val words = name.split(WHITESPACE).map { it.dropLeadingInvisibles() }.filter { it.isNotEmpty() }
    val first = words.firstOrNull() ?: return ""
    if (Character.UnicodeScript.of(first.codePointAt(0)) in SINGLE_INITIAL_SCRIPTS) {
        return first.firstGrapheme()
    }
    return words.take(2).joinToString("") { it.firstGrapheme().toInitialCase() }
}

/**
 * 轉成首字母的大寫。喬治亞文的大寫只用於整段文字，首字母維持原樣。
 *
 * @return 可以直接顯示的首字母
 */
private fun String.toInitialCase(): String =
    if (Character.UnicodeScript.of(codePointAt(0)) == Character.UnicodeScript.GEORGIAN) this else uppercase(Locale.ROOT)

/**
 * 去掉開頭的空白與隱形字元。從由右至左的 App 貼上的名字，開頭常帶看不見的方向標記。
 *
 * @return 從第一個看得見的字開始的字串
 */
private fun String.dropLeadingInvisibles(): String =
    dropWhile { it.isWhitespace() || it.category == CharCategory.FORMAT }

/** 詞與詞之間的空白，包含全形空白。 */
private val WHITESPACE: Regex = Regex("[\\s\\u00A0\\u3000]+")

/** 只取一個字當首字的文字系統：中日韓，以及相鄰字母會連在一起的連寫文字，例如阿拉伯文。 */
private val SINGLE_INITIAL_SCRIPTS: Set<Character.UnicodeScript> = setOf(
    Character.UnicodeScript.HAN,
    Character.UnicodeScript.HIRAGANA,
    Character.UnicodeScript.KATAKANA,
    Character.UnicodeScript.HANGUL,
    Character.UnicodeScript.BOPOMOFO,
    Character.UnicodeScript.ARABIC,
    Character.UnicodeScript.SYRIAC,
    Character.UnicodeScript.NKO,
    Character.UnicodeScript.MONGOLIAN,
    Character.UnicodeScript.MANDAIC,
)

/**
 * 使用者眼中的第一個字。
 *
 * emoji 與帶組合符號的字母由多個 `Char` 組成，直接取第一個 `Char` 會切壞它。
 *
 * @return 第一個完整的字；空字串時回傳空字串
 */
private fun String.firstGrapheme(): String {
    val boundary = BreakIterator.getCharacterInstance(Locale.ROOT).also { it.setText(this) }
    val end = boundary.next()
    return if (end == BreakIterator.DONE) "" else substring(0, end)
}

/** 頭像自己的版面數值，只放沒有對應 token 的尺寸。 */
private object LKAvatarDefaults {

    /** 人形字形相對於整個頭像的比例。 */
    const val GLYPH_RATIO: Float = 0.5f
}
