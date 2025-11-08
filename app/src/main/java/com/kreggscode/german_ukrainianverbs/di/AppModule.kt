package com.kreggscode.german_ukrainianverbs.di

import android.content.Context
import androidx.room.Room
import com.kreggscode.german_ukrainianverbs.data.local.VerbsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideVerbsDatabase(@ApplicationContext context: Context): VerbsDatabase {
        return Room.databaseBuilder(
            context,
            VerbsDatabase::class.java,
            "verbs_database"
        ).build()
    }
    
    @Provides
    @Singleton
    fun provideGermanVerbDao(database: VerbsDatabase) = database.germanVerbDao()
    
    @Provides
    @Singleton
    fun provideUkrainianVerbDao(database: VerbsDatabase) = database.ukrainianVerbDao()
    
    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient {
        return HttpClient(Android) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
            install(Logging) {
                level = LogLevel.INFO
            }
        }
    }
}
