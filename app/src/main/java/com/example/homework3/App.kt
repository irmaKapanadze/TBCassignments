package com.example.homework3

import android.app.Application
import com.example.homework3.data.network.RetrofitClient

class App : Application() {
    companion object {
        lateinit var retrofitClient: RetrofitClient
            private set
    }

    override fun onCreate() {
        super.onCreate()
        retrofitClient = RetrofitClient(this)
    }
}