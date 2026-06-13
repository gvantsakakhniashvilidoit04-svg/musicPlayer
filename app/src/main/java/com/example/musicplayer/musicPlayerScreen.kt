package com.example.musicplayer

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun TestScreen() {

    val totalSeconds = 227
    var currentSeconds by remember { mutableFloatStateOf(58f) }
    var isPlaying by remember { mutableStateOf(false) }
    var liked by remember { mutableStateOf(false) }

    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            delay(1000)
            if (currentSeconds < totalSeconds) {
                currentSeconds += 1f
            } else {
                isPlaying = false
            }
        }
    }

    val buttonSize by animateDpAsState(
        targetValue = if (isPlaying) 80.dp else 70.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "size"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFD54F))
            .padding(20.dp)
    ) {

        Text(
            text = "Now Playing",
            color = Color(0xFF3A2E00),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFFFC107)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "GOLDEN SKIES",
                color = Color(0xFF3A2E00),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 3.sp
            )
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Somewhere Over the Rainbow",
                    color = Color(0xFF2A2000),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Israel Kamakawiwoʻole",
                    color = Color(0xFF6B5A1E),
                    fontSize = 15.sp
                )
            }
            Icon(
                imageVector = if (liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = null,
                tint = Color(0xFF3A2E00),
                modifier = Modifier
                    .size(28.dp)
                    .clickable { liked = !liked }
            )
        }

        Spacer(Modifier.height(16.dp))

        Slider(
            value = currentSeconds,
            onValueChange = { currentSeconds = it },
            valueRange = 0f..totalSeconds.toFloat(),
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFF3A2E00),
                activeTrackColor = Color(0xFF3A2E00),
                inactiveTrackColor = Color(0xFFAD9433)
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = formatTime(currentSeconds.toInt()),
                color = Color(0xFF6B5A1E),
                fontSize = 13.sp
            )
            Text(
                text = formatTime(totalSeconds),
                color = Color(0xFF6B5A1E),
                fontSize = 13.sp
            )
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.SkipPrevious,
                contentDescription = null,
                tint = Color(0xFF3A2E00),
                modifier = Modifier.size(40.dp)
            )

            Box(
                modifier = Modifier
                    .size(buttonSize)
                    .clip(CircleShape)
                    .background(Color(0xFFE8954A))
                    .clickable { isPlaying = !isPlaying },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = Color(0xFFFFD54F),
                    modifier = Modifier.size(36.dp)
                )
            }

            Icon(
                imageVector = Icons.Filled.SkipNext,
                contentDescription = null,
                tint = Color(0xFF3A2E00),
                modifier = Modifier.size(40.dp)
            )
        }
    }
}

fun formatTime(seconds: Int): String {
    val m = seconds / 60
    val s = seconds % 60
    return "%d:%02d".format(m, s)
}

@Preview(showBackground = true)
@Composable
fun TestScreenPreview() {
    TestScreen()
}