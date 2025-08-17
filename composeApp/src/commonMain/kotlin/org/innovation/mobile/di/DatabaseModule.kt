package org.innovation.mobile.di


import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.innovation.mobile.data.database.AppDatabase
import org.innovation.mobile.data.repository.NotaRepository
import org.koin.dsl.module

fun getDatabaseModule() = module {
    single { getRoomDatabase(get()) }
    single { get<AppDatabase>().notaDao() }
    single { NotaRepository(get()) }
}

fun getRoomDatabase(builder: RoomDatabase.Builder<AppDatabase>): AppDatabase {
    return builder
        .setDriver(BundledSQLiteDriver())
        .build()
}