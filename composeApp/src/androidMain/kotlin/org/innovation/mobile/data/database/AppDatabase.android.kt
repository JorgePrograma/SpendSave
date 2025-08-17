package org.innovation.mobile.data.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

fun getDatabaseBuilder(ctx: Context): RoomDatabase.Builder<AppDatabase> {
    val appContext = ctx.applicationContext
    val dbFile = appContext.getDatabasePath("notas_app.db")
    return Room.databaseBuilder(
        appContext,
        AppDatabase::class.java,
        dbFile.absolutePath
    )
}