package com.example.minfadian.widget

import android.content.Context
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontStyle
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.glance.unit.Dp
import androidx.glance.unit.TextUnit
import com.example.minfadian.MainActivity
import com.example.minfadian.data.LawRepository

private val OFFSET_KEY = intPreferencesKey("manual_offset")
private val SEAL_RED = ColorProvider(0xFFB22222.toInt())

class MinfadianWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val state = getAppWidgetState(context, id)
        val offset = state[OFFSET_KEY] ?: 0
        val item = LawRepository.itemAt(offset)

        provideContent {
            GlanceTheme {
                Column(
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .padding(12.dp)
                        .background(GlanceTheme.colors.surface)
                        .cornerRadius(16.dp)
                        .clickable(actionStartActivity<MainActivity>()),
                    verticalAlignment = Alignment.Top
                ) {
                    // 顶部：标题 + 所属编
                    Row(
                        modifier = GlanceModifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "⚖️ 每日民法典",
                            style = TextStyle(
                                color = GlanceTheme.colors.onSurface,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                        )
                        Spacer(GlanceModifier.width(6.dp))
                        Text(
                            text = item.book,
                            style = TextStyle(
                                color = GlanceTheme.colors.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        )
                    }
                    Spacer(GlanceModifier.height(6.dp))
                    // 法条号 + 主题
                    Text(
                        text = "${item.article}　${item.title}",
                        style = TextStyle(
                            color = SEAL_RED,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    )
                    Spacer(GlanceModifier.height(4.dp))
                    // 原文
                    Text(
                        text = item.content,
                        style = TextStyle(
                            color = GlanceTheme.colors.onSurface,
                            fontSize = 12.sp
                        ),
                        maxLines = 5
                    )
                    Spacer(GlanceModifier.height(6.dp))
                    // 白话要点
                    Row(
                        modifier = GlanceModifier
                            .fillMaxWidth()
                            .background(GlanceTheme.colors.primaryContainer)
                            .cornerRadius(10.dp)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = "要点：${item.point}",
                            style = TextStyle(
                                color = GlanceTheme.colors.onPrimaryContainer,
                                fontStyle = FontStyle.Italic,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

class MinfadianWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = MinfadianWidget()
}

private val Int.dp: Dp get() = Dp(this.toFloat())
private val Int.sp: TextUnit get() = TextUnit(this.toFloat())
