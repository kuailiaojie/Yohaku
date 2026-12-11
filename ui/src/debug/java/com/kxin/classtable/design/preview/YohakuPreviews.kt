package com.kxin.classtable.design.preview

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kxin.classtable.design.BrandMark
import com.kxin.classtable.design.LocalYohakuColors
import com.kxin.classtable.design.YohakuButton
import com.kxin.classtable.design.YohakuCard
import com.kxin.classtable.design.YohakuCheckCircle
import com.kxin.classtable.design.YohakuChip
import com.kxin.classtable.design.YohakuDimens
import com.kxin.classtable.design.YohakuOutlineButton
import com.kxin.classtable.design.YohakuSegmentedControl
import com.kxin.classtable.design.YohakuSwitch
import com.kxin.classtable.design.YohakuTextField
import com.kxin.classtable.design.YohakuTheme
import com.kxin.classtable.design.YohakuTopBar
import com.kxin.classtable.design.YohakuType

/**
 * Compose previews for the public design system.
 *
 * Kept in the `debug` source set: previews are a development aid and do not
 * ship in the release AAR.
 */
@Preview(name = "Yohaku light", showBackground = true, widthDp = 420, heightDp = 900)
@Composable
private fun YohakuLightPreview() {
    YohakuTheme(darkTheme = false) { ComponentGallery() }
}

@Preview(
    name = "Yohaku dark",
    showBackground = true,
    widthDp = 420,
    heightDp = 900,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun YohakuDarkPreview() {
    YohakuTheme(darkTheme = true) { ComponentGallery() }
}

@Preview(name = "Brand mark", showBackground = true, widthDp = 240, heightDp = 240)
@Composable
private fun BrandMarkPreview() {
    YohakuTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(LocalYohakuColors.current.paper),
            contentAlignment = Alignment.Center,
        ) {
            BrandMark(reveal = 1f, sheen = 1f, modifier = Modifier.size(160.dp))
        }
    }
}

@Composable
private fun ComponentGallery() {
    val colors = LocalYohakuColors.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.paper)
            .padding(YohakuDimens.screenPadding),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(text = "Yohaku", style = YohakuType.title24, color = colors.neutral10)
        Text(
            text = "纸面、和色与留白",
            style = YohakuType.copy14,
            color = colors.neutral7,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            YohakuButton(text = "主要操作", onClick = {})
            YohakuOutlineButton(text = "次要操作", onClick = {})
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            YohakuChip(text = "选中", selected = true, onClick = {})
            YohakuChip(text = "未选", selected = false, onClick = {})
            YohakuCheckCircle(completed = true, onToggle = {})
        }
        YohakuSegmentedControl(
            options = listOf("周", "日"),
            selectedIndex = 0,
            onSelect = {},
        )
        YohakuCard(accentBar = true) {
            Text(
                text = "课程卡片",
                style = YohakuType.courseName,
                color = colors.neutral9,
            )
            Text(
                text = "08:00 - 09:35 · 教三 201",
                style = YohakuType.cellTime,
                color = colors.neutral6,
            )
        }
        YohakuSwitch(checked = true, onCheckedChange = {})
        YohakuTextField(
            value = "",
            onValueChange = {},
            label = "课程名",
            placeholder = "例如：高等数学",
        )
        YohakuTopBar(title = "设置")
    }
}
