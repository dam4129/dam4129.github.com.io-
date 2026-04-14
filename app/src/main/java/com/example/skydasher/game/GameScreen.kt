package com.example.skydasher.game

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skydasher.ads.AdController
import kotlinx.coroutines.delay

@Composable
fun GameScreen(adController: AdController, vm: GameViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current
    val activity = context.findActivity()

    LaunchedEffect(state.isRunning) {
        while (state.isRunning) {
            delay(16)
            vm.tick()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF081026)),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Score: ${state.score}", color = Color.White, style = MaterialTheme.typography.headlineSmall)
            Text("Record: ${state.bestScore}", color = Color.LightGray)
            Text("Vies: ${state.lives}", color = Color(0xFF80DEEA))
            if (state.message.isNotBlank()) {
                Text(state.message, color = Color(0xFFFFD54F))
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .pointerInput(Unit) {
                    detectDragGestures { _, dragAmount ->
                        vm.movePlayer(dragAmount.x / size.width)
                    }
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val ship = Offset(size.width * state.playerX, size.height * 0.85f)
                drawCircle(color = Color.Cyan, radius = 22f, center = ship)

                state.obstacles.forEach {
                    drawCircle(
                        color = Color(0xFFFF7043),
                        radius = size.minDimension * it.radius,
                        center = Offset(size.width * it.x, size.height * it.y)
                    )
                }
            }
        }

        if (!state.isRunning) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(onClick = { vm.startGame() }) {
                    Text("Jouer")
                }
                if (state.bonusReady && activity != null) {
                    Button(onClick = {
                        adController.showRewardedIfReady(
                            activity = activity,
                            onRewardEarned = vm::applyReward,
                            onDismissed = {}
                        )
                    }) {
                        Text("Regarder une pub pour continuer")
                    }
                }
                if (activity != null && state.score > 0) {
                    Button(onClick = {
                        adController.showInterstitialIfReady(activity) { }
                    }) {
                        Text("Pub optionnelle (soutenir le jeu)")
                    }
                }
            }
        }

        AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            factory = { adController.createBannerView() }
        )
    }
}

private tailrec fun Context.findActivity(): Activity? {
    return when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }
}
