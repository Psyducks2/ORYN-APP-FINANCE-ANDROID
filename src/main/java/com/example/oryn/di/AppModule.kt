/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.di

import android.app.Application
import androidx.room.Room
import com.example.oryn.data.local.OrynDatabase
import com.example.oryn.data.local.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideOrynDatabase(app: Application): OrynDatabase {
        return Room.databaseBuilder(
            app,
            OrynDatabase::class.java,
            "oryn_database"
        )
        .fallbackToDestructiveMigration() // Permite recriar o banco em caso de conflito de versão
        .build()
    }
    
    @Provides
    @Singleton
    fun provideTransactionDao(database: OrynDatabase): TransactionDao {
        return database.transactionDao()
    }
}
