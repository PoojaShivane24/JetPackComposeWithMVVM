package com.example.jetpackmvvm

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class Tweetsy : Application() {
    init {
        android.util.Log.e("APP", "Tweetsy loaded")
    }
}