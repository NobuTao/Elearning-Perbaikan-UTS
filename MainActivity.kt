package com.example.elearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.elearning.ui.theme.CatatanScreen
import com.example.elearning.ui.theme.ElearningTheme

/**
 * MainActivity adalah titik masuk (entry point) utama aplikasi Portal E-Learning.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ElearningTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CatatanScreen()
                }
            }
        }
    }
}

/**
 * Preview untuk MainActivity pada Android Studio Preview.
 */
@Preview(showBackground = true)
@Composable
private fun MainActivityPreview() {
    ElearningTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            CatatanScreen()
        }
    }
}
