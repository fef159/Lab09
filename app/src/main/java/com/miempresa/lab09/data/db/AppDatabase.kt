package com.miempresa.lab09.data.db


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.miempresa.lab09.data.dao.InstructorDao
import com.miempresa.lab09.data.dao.CursoDao
import com.miempresa.lab09.data.model.Instructor
import com.miempresa.lab09.data.model.Curso

@Database(entities = [Instructor::class, Curso::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun instructorDao(): InstructorDao
    abstract fun cursoDao(): CursoDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }

        private fun buildDatabase(context: Context) =
            Room.databaseBuilder(context.applicationContext,
                AppDatabase::class.java, "tecsup_db.db")
                .fallbackToDestructiveMigration() // para el laboratorio (no usar en producción sin pensar)
                .build()
    }
}