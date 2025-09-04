package com.flaao0.vknewsclient

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import com.flaao0.vknewsclient.ui.theme.PostCard
import com.flaao0.vknewsclient.ui.theme.VkNewsClientTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            VkNewsClientTheme {
                Box(modifier = Modifier.background(MaterialTheme.colorScheme.primary)) {
                    PostCard()
                }
            }
        }
    }
}
