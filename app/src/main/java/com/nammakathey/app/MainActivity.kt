package com.nammakathey.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.nammakathey.app.ui.NammaKatheyApp
import com.nammakathey.app.ui.NammaKatheyViewModel
import com.nammakathey.app.ui.NammaKatheyViewModelFactory
import com.nammakathey.app.ui.theme.NammaKatheyTheme

class MainActivity : ComponentActivity() {
    private val viewModel: NammaKatheyViewModel by viewModels {
        val app = application as NammaKatheyApplication
        NammaKatheyViewModelFactory(app.heroRepository, app.preferencesRepository, app.userRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NammaKatheyTheme {
                NammaKatheyApp(viewModel)
            }
        }
    }
}
