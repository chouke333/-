package com.example.minfadian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * 极简说明页：长按桌面 → 小组件 → 找到“每日民法典”添加到桌面即可。
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "⚖️ 每日民法典",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        modifier = Modifier.padding(top = 12.dp),
                        text = "使用方法：回到桌面，长按空白处 →「小组件 / 微件」→ 找到「每日民法典」→ 拖到桌面。\n\n小组件每天自动更新一条民法典精选条款，点击可打开本页。",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
