package tech.bam.interview.ds.sample.ui

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.koin.androidx.compose.KoinAndroidContext
import org.koin.androidx.compose.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI
import tech.bam.interview.ds.sample.ui.home.HomeScreen
import tech.bam.interview.ds.sample.ui.showroom.ShapeSliderShowroom
import tech.bam.interview.ds.sample.ui.showroom.shape.circle.CircleElementShowroomScreen
import tech.bam.interview.ds.sample.ui.showroom.shape.square.SquareElementShowroomScreen
import tech.bam.interview.ds.theme.DSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App {
                val navHostController = rememberNavController()
                NavHost(
                    navController = navHostController,
                    startDestination = HomeScreen.route,
                ) {
                    composable(HomeScreen.route) {
                        HomeScreen(navHostController, koinViewModel())
                    }
                    composable(CircleElementShowroomScreen.route) {
                        CircleElementShowroomScreen(navHostController, koinViewModel())
                    }
                    composable(SquareElementShowroomScreen.route) {
                        SquareElementShowroomScreen(navHostController, koinViewModel())
                    }
                    composable("shapeSlider") {
                        ShapeSliderShowroom(navHostController)
                    }
                }
            }
        }
    }

    @OptIn(KoinExperimentalAPI::class)
    @Composable
    fun App(
        content: @Composable () -> Unit,
    ) {
        KoinAndroidContext {
            DSTheme {
                val view = LocalView.current
                if (!view.isInEditMode) {
                    val color = DSTheme.colors.background.primary

                    SideEffect {
                        val window = (view.context as Activity).window
                        WindowCompat.setDecorFitsSystemWindows(window, false)
                        window.statusBarColor = color.toArgb()
                        window.navigationBarColor = Color.TRANSPARENT
                    }
                }
                content()
            }
        }
    }
}
