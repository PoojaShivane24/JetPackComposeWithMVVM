package com.example.jetpackmvvm.viewmodels

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackmvvm.models.Tweet
import com.example.jetpackmvvm.repository.TweetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class DetailTweetViewModel @Inject constructor(private val tweetRepository: TweetRepository,
    private val savedStateHandle: SavedStateHandle) : ViewModel() {

    val tweets : StateFlow<List<Tweet>>
        get() {
            return tweetRepository.tweets
        }

    init {
        viewModelScope.launch {
            val category = savedStateHandle.get<String>("category") ?: "life"
            tweetRepository.getTweetsList(category)
        }
    }

}