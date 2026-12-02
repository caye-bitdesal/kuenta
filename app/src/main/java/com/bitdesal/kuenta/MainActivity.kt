package com.bitdesal.kuenta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.bitdesal.kuenta.ui.navigation.KuentaNavHost
import com.bitdesal.kuenta.ui.theme.KuentaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            KuentaTheme {
                KuentaNavHost()
            }
        }
    }
}
