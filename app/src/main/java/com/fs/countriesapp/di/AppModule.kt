package com.fs.countriesapp.di

import com.fs.countriesapp.BuildConfig
import com.fs.countriesapp.data.remote.CountriesServiceApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import kotlin.coroutines.CoroutineContext

@Module
@InstallIn(value = [SingletonComponent::class])
object AppModule {

    @Singleton
    @Provides
    fun providesCoroutinesContext(): CoroutineContext {
        return Dispatchers.IO
    }

    @Singleton
    @Provides
    fun provideRetrofit(): Retrofit {
        return Retrofit
            .Builder()
            .baseUrl(BuildConfig.COUNTRIES_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Singleton
    @Provides
    fun providesCountriesServiceApi(
        retrofit: Retrofit
    ): CountriesServiceApi {
        return retrofit.create(CountriesServiceApi::class.java)
    }

}
