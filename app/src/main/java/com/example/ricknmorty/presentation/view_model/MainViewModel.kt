package com.example.ricknmorty.presentation.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.ricknmorty.domain.usecase.GetCharacterUseCase
import com.example.ricknmorty.domain.model.Result
import com.example.ricknmorty.presentation.models.UIState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class MainViewModel(private  val getCharacterUseCase: GetCharacterUseCase) : ViewModel() {

    private val _state = MutableStateFlow<UIState<List<Result>>>(UIState.Loading)
    val state: StateFlow<UIState<List<Result>>> = _state.asStateFlow()

    init {
        loadProducts()
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _state.value = UIState.Loading
            try {
                val characters = getCharacterUseCase()
                Log.d("ololo",characters.toString())
                _state.value = UIState.Success(characters.results)

            } catch (e: Exception) {
                _state.value = UIState.Error(e.toString())

            }
        }
    }


}