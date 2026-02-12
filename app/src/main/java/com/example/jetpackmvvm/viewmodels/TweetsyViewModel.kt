package com.example.jetpackmvvm.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackmvvm.models.Tweet
import com.example.jetpackmvvm.repository.TweetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class TweetsyViewModel @Inject constructor(private val tweetRepository: TweetRepository) : ViewModel() {

    val category : StateFlow<List<String>>
        get() {
            return tweetRepository.categories
        }

    init {
        viewModelScope.launch {
            tweetRepository.getCategories()
        }
    }

}