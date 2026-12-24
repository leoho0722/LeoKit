package io.github.leoho0722.leokit.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import io.github.leoho0722.leokit.LKTheme
import io.github.leoho0722.leokit.tokens.LKShapes
import io.github.leoho0722.leokit.tokens.LKSize
import io.github.leoho0722.leokit.tokens.LKSpacing

/**
 * 從一個觸發點展開的動作清單。
 *
 * 用 Material 的 `DropdownMenu`，展開位置、鍵盤行為與點外面關閉都由它處理。
 * 展開與收起的狀態由呼叫端持有，這個元件不自己記。
 * 行動端超過六項時不要用選單，改用 [LKSheet]。
 * 只有圖示的觸發點一定要有標籤，例如「更多動作」。
 *
 * @param expanded 選單目前是否展開
 * @param onDismissRequest 點外面或按返回時呼叫，呼叫端在這裡把它收起來
 * @param items 選單裡的項目，可以是動作、分隔線或群組標題
 * @param modifier 由呼叫端套在選單面上的修飾子
 */
@Composable
public fun LKMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    items: List<LKMenuItem>,
    modifier: Modifier = Modifier,
) {
    val colors = LKTheme.colors
    val typography = LKTheme.typography

    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        shape = LKShapes.lg,
        containerColor = colors.bgElevated,
    ) {
        items.forEach { item ->
            when (item) {
                is LKMenuItem.Separator -> HorizontalDivider(color = colors.borderSubtle)

                is LKMenuItem.Group -> Text(
                    text = item.title,
                    style = typography.labelSm,
                    color = colors.textSecondary,
                    modifier = Modifier.padding(
                        horizontal = LKSpacing.spacing12,
                        vertical = LKSpacing.spacing8,
                    ),
                )

                is LKMenuItem.Action -> DropdownMenuItem(
                    text = {
                        Text(
                            text = item.label,
                            style = typography.body,
                            color = when {
                                !item.isEnabled -> colors.textDisabled
                                item.isDanger -> colors.danger
                                else -> colors.textPrimary
                            },
                        )
                    },
                    onClick = item.onSelect,
                    // 打勾圖示不會被朗讀，單選項的選取狀態要靠語意告訴 TalkBack
                    modifier = item.isChecked?.let { isChecked ->
                        Modifier.semantics {
                            role = Role.RadioButton
                            selected = isChecked
                        }
                    } ?: Modifier,
                    leadingIcon = item.icon?.let {
                        {
                            Icon(
                                imageVector = it,
                                contentDescription = null,
                                modifier = Modifier.size(LKSize.iconMd),
                            )
                        }
                    },
                    trailingIcon = if (item.isChecked == true) {
                        {
                            Icon(
                                imageVector = LKIcons.Check,
                                contentDescription = null,
                                modifier = Modifier.size(LKSize.iconMd),
                            )
                        }
                    } else {
                        null
                    },
                    enabled = item.isEnabled,
                    colors = MenuDefaults.itemColors(
                        textColor = if (item.isDanger) colors.danger else colors.textPrimary,
                        leadingIconColor = if (item.isDanger) colors.danger else colors.textSecondary,
                        trailingIconColor = colors.brand,
                        disabledTextColor = colors.textDisabled,
                        disabledLeadingIconColor = colors.textDisabled,
                        disabledTrailingIconColor = colors.textDisabled,
                    ),
                )
            }
        }
    }
}
