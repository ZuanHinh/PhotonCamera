package com.hinnka.mycamera.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hinnka.mycamera.camera.HuaweiFix

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HuaweiFixSetting(modifier: Modifier = Modifier) {
    if (!HuaweiFix.isHuawei()) return
    val context = LocalContext.current
    var selected by remember { mutableStateOf(HuaweiFix.get(context)) }
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Huawei Fixes",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Sửa lỗi riêng cho máy Huawei, mặc định None (không tự bật). Huawei Mate 20 Series gồm: quay 4K trực tiếp không LUT (tele không đơ), ảnh giới hạn 8MP (tele không đơ), cân bằng trắng thủ công bằng preset, nhãn ultrawide 14mm.",
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 13.sp,
            lineHeight = 18.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(0 to "None", 1 to "Huawei Mate 20 Series").forEach { (value, label) ->
                val isSel = selected == value
                Box(
                    modifier = Modifier
                        .width(150.dp)
                        .height(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSel) Color(0xFFFF6B35) else Color.White.copy(alpha = 0.1f))
                        .clickable {
                            HuaweiFix.set(context, value)
                            selected = value
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = if (isSel) Color.White else Color.White.copy(alpha = 0.7f),
                        fontSize = 12.sp,
                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
