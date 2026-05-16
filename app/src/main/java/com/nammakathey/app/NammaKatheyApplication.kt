package com.nammakathey.app
import android.app.Application
import androidx.room.Room
import com.nammakathey.app.data.AppDatabase
import com.nammakathey.app.data.HeroRepository
import com.nammakathey.app.data.PreferencesRepository
import com.nammakathey.app.data.UserRepository

class NammaKatheyApplication : Application() {
    lateinit var heroRepository: HeroRepository
        private set
    lateinit var preferencesRepository: PreferencesRepository
        private set
    lateinit var userRepository: UserRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val database = Room.databaseBuilder(this, AppDatabase::class.java, "namma_kathey.db")
            .fallbackToDestructiveMigration()
            .build()
        preferencesRepository = PreferencesRepository(this)
        heroRepository = HeroRepository(database.progressDao())
        userRepository = UserRepository(database.userDao())
    }
}
