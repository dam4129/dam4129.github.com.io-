package com.example.skydasher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.skydasher.ads.RememberAdController
import com.example.skydasher.game.GameScreen
import com.google.android.gms.ads.MobileAds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this)

        setContent {
            val adController = RememberAdController()
            GameScreen(adController = adController)
        }
    }
}
