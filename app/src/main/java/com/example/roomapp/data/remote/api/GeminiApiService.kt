package com.example.roomapp.data.remote.api

import com.example.roomapp.data.remote.model.GeminiRequestModel
import com.example.roomapp.data.remote.model.GeminiResponseModel
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface GeminiApiService {

    @POST("v1beta/models/gemini-2.5-flash:generateContent")
    suspend fun generateContent(
        @Body request: GeminiRequestModel,
        @Header("x-goog-api-key") apiKey: String
    ): retrofit2.Response<GeminiResponseModel>
}

//api key : AIzaSyDnOMVAKl2sn9KFaPtgkwW3Br59CEzTrFk