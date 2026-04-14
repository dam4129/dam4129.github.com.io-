package com.example.skydasher.game

import androidx.compose.ui.geometry.Offset
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.abs
import kotlin.random.Random

data class Obstacle(val x: Float, val y: Float, val radius: Float, val speed: Float)

data class GameState(
    val playerX: Float = 0.5f,
    val score: Int = 0,
    val bestScore: Int = 0,
    val lives: Int = 3,
    val isRunning: Boolean = false,
    val obstacles: List<Obstacle> = emptyList(),
    val bonusReady: Boolean = false,
    val message: String = "Touchez pour commencer"
)

class GameViewModel : ViewModel() {
    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state

    fun startGame() {
        _state.update {
            it.copy(
                isRunning = true,
                score = 0,
                lives = 3,
                obstacles = List(4) { spawnObstacle() },
                message = "Evitez les asteroides !"
            )
        }
    }

    fun movePlayer(delta: Float) {
        _state.update {
            it.copy(playerX = (it.playerX + delta).coerceIn(0.05f, 0.95f))
        }
    }

    fun tick() {
        _state.update { current ->
            if (!current.isRunning) return@update current

            var hit = false
            val moved = current.obstacles.map { obstacle ->
                val newY = obstacle.y + obstacle.speed
                val respawn = if (newY > 1.15f) spawnObstacle(y = -0.1f) else obstacle.copy(y = newY)
                if (!hit && abs(respawn.y - 0.85f) < respawn.radius + 0.03f &&
                    abs(respawn.x - current.playerX) < respawn.radius + 0.03f
                ) {
                    hit = true
                }
                respawn
            }

            val nextLives = if (hit) current.lives - 1 else current.lives
            val nextScore = current.score + 1
            val done = nextLives <= 0

            current.copy(
                obstacles = moved,
                lives = nextLives,
                score = nextScore,
                bestScore = maxOf(current.bestScore, nextScore),
                isRunning = !done,
                bonusReady = done && nextScore >= 150,
                message = if (done) "Partie terminée" else ""
            )
        }
    }

    fun applyReward() {
        _state.update {
            if (it.isRunning) it else it.copy(lives = 1, isRunning = true, bonusReady = false, message = "Seconde chance !")
        }
    }

    private fun spawnObstacle(y: Float = Random.nextFloat()): Obstacle {
        return Obstacle(
            x = Random.nextFloat() * 0.9f + 0.05f,
            y = y,
            radius = Random.nextFloat() * 0.03f + 0.03f,
            speed = Random.nextFloat() * 0.012f + 0.008f
        )
    }
}
