package com.cbmedia.timergame.ui.screens.config

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.cbmedia.timergame.data.GameRepository

class ConfigViewModelFactory(
    private val repository: GameRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ConfigViewModel(repository) as T
    }
}
