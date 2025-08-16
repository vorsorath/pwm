package com.hugerot.mystock.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

/**
 * Classe principale de la base de données Room.
 * C'est un singleton pour s'assurer qu'une seule instance de la base de données
 * est ouverte à la fois dans l'application.
 */
@Database(entities = [Product::class], version = 1, exportSchema = false)
@TypeConverters(DateConverter::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "inventory_database"
                )
                    .fallbackToDestructiveMigration() // Gère les migrations de manière simple
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
