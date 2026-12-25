package com.universalbrowser.app.core.icons

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.request.CachePolicy
import coil.request.ImageRequest

@Composable
fun RealSiteIcon(
    url: String,
    customIconUrl: String? = null,
    label: String = "",
    size: Dp = 44.dp,
    cornerRadius: Dp = 12.dp,
    modifier: Modifier = Modifier
) {
    val host = remember(url) {
        runCatching { Uri.parse(url).host.orEmpty().removePrefix("www.") }.getOrDefault("")
    }
    val initialUrl = remember(customIconUrl, host) {
        when {
            !customIconUrl.isNullOrBlank() -> customIconUrl
            host.isNotBlank() -> "https://www.google.com/s2/favicons?domain=$host&sz=128"
            else -> ""
        }
    }
    val fallbackUrl = remember(host) {
        if (host.isNotBlank()) "https://icons.duckduckgo.com/ip3/$host.ico" else ""
    }
    var activeModel by remember(initialUrl) { mutableStateOf(initialUrl) }
    var exhausted by remember(initialUrl) { mutableStateOf(initialUrl.isBlank()) }

    val letter = remember(label, host) {
        val src = label.ifBlank { host }
        src.firstOrNull()?.uppercaseChar()?.toString() ?: "W"
    }
    val bgColor = remember(host) {
        val palette = listOf(
            Color(0xFF3B82F6),
            Color(0xFF10B981),
            Color(0xFFF59E0B),
            Color(0xFFEC4899),
            Color(0xFF8B5CF6),
            Color(0xFF06B6D4)
        )
        palette[(host.hashCode() and Int.MAX_VALUE) % palette.size]
    }

    if (exhausted || activeModel.isBlank()) {
        Box(
            modifier = modifier
                .size(size)
                .clip(RoundedCornerShape(cornerRadius))
                .background(bgColor.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = letter,
                color = bgColor,
                fontSize = (size.value * 0.42f).sp,
                fontWeight = FontWeight.Bold
            )
        }
        return
    }

    val context = LocalContext.current
    val request = ImageRequest.Builder(context)
        .data(activeModel)
        .crossfade(true)
        .diskCachePolicy(CachePolicy.ENABLED)
        .memoryCachePolicy(CachePolicy.ENABLED)
        .build()

    SubcomposeAsyncImage(
        model = request,
        contentDescription = label.ifBlank { host },
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius)),
        contentScale = ContentScale.Crop,
        loading = {
            Box(
                modifier = Modifier
                    .size(size)
                    .clip(RoundedCornerShape(cornerRadius))
                    .background(bgColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = letter,
                    color = bgColor,
                    fontSize = (size.value * 0.38f).sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        onError = {
            if (activeModel == fallbackUrl || fallbackUrl.isBlank()) {
                exhausted = true
            } else {
                activeModel = fallbackUrl
            }
        }
    )
}
