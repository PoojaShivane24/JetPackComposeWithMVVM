package com.example.jetpackmvvm.repository

import com.example.jetpackmvvm.models.Tweet
import com.example.jetpackmvvm.network.ApiInterface
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class TweetRepository @Inject constructor(private val apiInterface: ApiInterface) {

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories : StateFlow<List<String>>
        get() {
            return _categories
        }

    private val _tweets = MutableStateFlow<List<Tweet>>(emptyList())
    val tweets : StateFlow<List<Tweet>>
        get() {
            return _tweets
        }

    suspend fun getCategories() {
        val response = apiInterface.getCategories()
        if (response.isSuccessful && response.body() != null) {
            _categories.emit(response.body()!!)
        }
    }

    suspend fun getTweetsList(category : String) {
        val response = apiInterface.getTweets("tweets[?(@.category==\"$category\")]")
        if (response.isSuccessful && response.body() != null) {
            _tweets.emit(response.body()!!)
        }
    }
}