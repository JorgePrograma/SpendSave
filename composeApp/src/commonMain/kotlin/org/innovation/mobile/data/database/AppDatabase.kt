package org.innovation.mobile.data.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import org.innovation.mobile.data.database.dao.NotaDao
import org.innovation.mobile.data.database.entity.Nota

@Database(entities = [Nota::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun notaDao(): NotaDao
}

// El compilador de Room generará las implementaciones 'actual'
@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}