
package com.example.fotosmarte

import android.app.Application
import com.example.fotosmarte.data.AppContainer
import com.example.fotosmarte.data.DefaultAppContainer

class MarsPhotosApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
