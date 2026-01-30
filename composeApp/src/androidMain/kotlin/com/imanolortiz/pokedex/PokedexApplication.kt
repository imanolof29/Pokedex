package com.imanolortiz.pokedex

import android.app.Application
import com.imanolortiz.pokedex.di.initKoin
import org.koin.android.ext.koin.androidContext

class PokedexApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@PokedexApplication)
        }
    }
}
