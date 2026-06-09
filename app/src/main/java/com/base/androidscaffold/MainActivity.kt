package com.base.androidscaffold

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.base.androidscaffold.navigation.AppNavGraph
import com.base.androidscaffold.ui.theme.AndroidScaffoldTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidScaffoldTheme {
                AppNavGraph()
            }
        }
    }
}
