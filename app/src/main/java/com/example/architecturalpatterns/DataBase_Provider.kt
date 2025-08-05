package com.example.architecturalpatterns

import android.content.Context
import androidx.room.Room

object DataBaseProvider{
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase{
        return INSTANCE ?: synchronized (this){
            Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "my_app_db"
            ).build().also { INSTANCE = it }
        }
    }
}