package com.example.labofinalmoviles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.labofinalmoviles.model.Meal
import com.example.labofinalmoviles.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {

    private val _meals =
        MutableStateFlow<List<Meal>>(emptyList())
    val meals: StateFlow<List<Meal>> = _meals

    private val _loading =
        MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error =
        MutableStateFlow("")
    val error: StateFlow<String> = _error

    init {
        getMeals()
    }

    private fun getMeals() {

        viewModelScope.launch {

            _loading.value = true

            try {

                val response =
                    RetrofitInstance.api.getMeals()

                _meals.value =
                    response.meals

            } catch (e: Exception) {

                _error.value =
                    e.message ?: "Error desconocido"

            } finally {

                _loading.value = false

            }
        }
    }
}