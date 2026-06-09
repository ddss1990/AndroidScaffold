package com.base.androidscaffold

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.base.androidscaffold.navigation.AppNavGraph
import com.base.androidscaffold.ui.theme.AndroidScaffoldTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()
    private val appLevelViewModel: AppLevelViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidScaffoldTheme {
                AppNavGraph(
                    mainViewModel = mainViewModel,
                    appLevelViewModel = appLevelViewModel,
                )
            }
        }
    }
}
