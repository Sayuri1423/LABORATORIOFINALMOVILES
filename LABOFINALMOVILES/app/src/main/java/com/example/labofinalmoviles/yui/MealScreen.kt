package com.example.labofinalmoviles.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.labofinalmoviles.model.Meal
import com.example.labofinalmoviles.viewmodel.MealViewModel

@Composable
fun MealScreen(
    viewModel: MealViewModel = viewModel()
) {

    val meals by viewModel.meals.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    when {

        loading -> {

            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                CircularProgressIndicator()
            }
        }

        error.isNotEmpty() -> {

            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                Text(text = error)
            }
        }

        else -> {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp)
            ) {

                items(meals) { meal ->

                    MealCard(meal)
                }
            }
        }
    }
}