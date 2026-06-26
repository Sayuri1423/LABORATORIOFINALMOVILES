package com.example.labofinalmoviles.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.labofinalmoviles.model.Meal

@Composable
fun MealCard(meal: Meal) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Column {

            AsyncImage(
                model = meal.strMealThumb,
                contentDescription = meal.strMeal,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                Text(
                    text = meal.strMeal
                )

                Text(
                    text = "Categoría: ${meal.strCategory}"
                )

                Text(
                    text = "Origen: ${meal.strArea}"
                )
            }
        }
    }
}