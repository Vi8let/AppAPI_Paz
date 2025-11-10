package com.paz.myapp.data.remote

import com.paz.myapp.data.model.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<Post>
}