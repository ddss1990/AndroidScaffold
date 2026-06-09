package com.base.androidscaffold

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.base.androidscaffold.navigation.AppNavGraph
import com.base.androidscaffold.ui.theme.AndroidScaffoldTheme

class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels {
        MainViewModelFactory(
            repository = (application as DemoApplication).appContainer.counterRepository,
        )
    }
    private val discoverViewModel: DiscoverViewModel by viewModels {
        DiscoverViewModelFactory(
            featuredPostRepository = (application as DemoApplication).appContainer.featuredPostRepository,
        )
    }
    private val appLevelViewModel: AppLevelViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidScaffoldTheme {
                AppNavGraph(
                    mainViewModel = mainViewModel,
                    discoverViewModel = discoverViewModel,
                    appLevelViewModel = appLevelViewModel,
                )
            }
        }
    }
}
