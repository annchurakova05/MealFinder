package com.example.mealfinder.di

import android.app.Application
import androidx.room.Room
import com.example.mealfinder.data.local.MealsDatabase
import com.example.mealfinder.data.remote.dto.MealApi
import com.example.mealfinder.data.repository.MealRepository
import com.example.mealfinder.data.repository.MealRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    private const val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideMealApi(retrofit: Retrofit): MealApi =
        retrofit.create(MealApi::class.java)

    @Provides
    @Singleton
    fun provideDatabase(app: Application): MealsDatabase =
        Room.databaseBuilder(
            app,
            MealsDatabase::class.java,
            "meals_db"
        ).build()

    @Provides
    @Singleton
    fun provideMealDao(db: MealsDatabase) = db.mealDao()

    @Provides
    @Singleton
    fun provideMealRepository(
        api: MealApi,
        dao: com.example.mealfinder.data.local.MealDao
    ): MealRepository = MealRepositoryImpl(api, dao)
}