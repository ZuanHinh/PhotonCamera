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
import com.hinnka.mycamera.camera.DirectMode

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DirectVideoSetting(modifier: Modifier = Modifier) {
    if (!DirectMode.isHuawei()) return
    val context = LocalContext.current
    var enabled by remember { mutableStateOf(DirectMode.getEnabled(context)) }
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Quay 4K trực tiếp (Huawei, không LUT)",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "Chỉ áp dụng khi quay 4K: camera ghi thẳng vào bộ mã hóa như OpenCamera để zoom qua tele (3x) không bị đơ và giữ chống rung quang học. Đổi lại không có LUT và hiệu ứng màu. Đổi xong hãy thoát hẳn rồi mở lại app.",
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
            listOf(false to "Tắt", true to "Bật").forEach { (value, label) ->
                val selected = enabled == value
                Box(
                    modifier = Modifier
                        .width(96.dp)
                        .height(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (selected) Color(0xFFFF6B35) else Color.White.copy(alpha = 0.1f))
                        .clickable {
                            DirectMode.setEnabled(context, value)
                            enabled = value
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = if (selected) Color.White else Color.White.copy(alpha = 0.7f),
                        fontSize = 12.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
