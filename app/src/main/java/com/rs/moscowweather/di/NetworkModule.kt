package com.rs.moscowweather.di

import android.content.Context
import com.rs.data.source.ApiKey
import com.rs.data.source.BaseUrl
import com.rs.data.source.INetworkDataSource
import com.rs.data.source.NetworkDataSource
import com.rs.moscowweather.R
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    @BaseUrl1
    @JvmName("provideBaseUrl")
    fun provideBaseUrl(@ApplicationContext context: Context) : BaseUrl {
        val url = context.getString(R.string.base_url)
        return BaseUrl(url)
    }


    // API ключ храниться как строковый ресурс для упрощения тестового проекта.
    @Provides
    @Singleton
    @ApiKey1
    @JvmName("provideApiKey")
    fun provideApiKey(@ApplicationContext context: Context) : ApiKey {
        val key = context.getString(R.string.api_key)
        return ApiKey(key)
    }

    @Provides
    @Singleton
    @JvmName("provideNetworkSource")
    fun provideNetworkSource(
        @BaseUrl1 baseUrl: BaseUrl,
        @ApiKey1 apiKey: ApiKey
    ): NetworkDataSource = NetworkDataSource(baseUrl, apiKey)

    @Module
    @InstallIn(SingletonComponent::class)
    interface Bindings{
        @Binds
        fun bindNetwork(nds: NetworkDataSource) : INetworkDataSource
    }

    @Qualifier
    @Retention(AnnotationRetention.RUNTIME)
    annotation class ApiKey1

    @Qualifier
    @Retention(AnnotationRetention.RUNTIME)
    annotation class BaseUrl1
}