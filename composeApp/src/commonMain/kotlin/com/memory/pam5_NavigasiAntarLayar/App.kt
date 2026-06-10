package com.memory.pam5_NavigasiAntarLayar

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.memory.pam5_NavigasiAntarLayar.navigation.AppNavigation
import com.memory.pam5_NavigasiAntarLayar.viewmodel.ThemeViewModel

@Composable
fun App() {
    val themeViewModel: ThemeViewModel = viewModel()
    val isDarkMode = themeViewModel.isDarkMode.collectAsState().value

    MaterialTheme(
        colorScheme = if (isDarkMode) darkColorScheme() else lightColorScheme()
    ) {
        AppNavigation(themeViewModel = themeViewModel)
    }
}