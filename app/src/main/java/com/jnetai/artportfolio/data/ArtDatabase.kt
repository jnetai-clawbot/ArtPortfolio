package com.jnetai.artportfolio.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [Artwork::class, Sale::class, Exhibition::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class ArtDatabase : RoomDatabase() {
    abstract fun dao(): ArtDao
    companion object {
        @Volatile private var INSTANCE: ArtDatabase? = null
        fun getInstance(context: Context): ArtDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(context, ArtDatabase::class.java, "art_portfolio.db")
                .fallbackToDestructiveMigration().build().also { INSTANCE = it }
        }
    }
}