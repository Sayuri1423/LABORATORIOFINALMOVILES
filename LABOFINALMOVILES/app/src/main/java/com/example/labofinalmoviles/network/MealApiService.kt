package com.example.labofinalmoviles.network


import com.example.labofinalmoviles.model.MealResponse
import retrofit2.http.GET

interface MealApiService {

    @GET("search.php?s=")
    suspend fun getMeals(): MealResponse

}