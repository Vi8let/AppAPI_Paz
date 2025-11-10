package com.paz.myapp.repository


import com.paz.myapp.data.model.Post
import com.paz.myapp.data.remote.RetrofitInstance

class PostRepository {
    suspend fun getPosts(): List<Post> {
        return RetrofitInstance.api.getPosts()
    }
}
