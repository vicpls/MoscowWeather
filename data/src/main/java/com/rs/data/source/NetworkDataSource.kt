package com.rs.data.source

import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

interface INetworkDataSource{
    suspend fun getWhetherFc(coordinates: String, days: Int): WhetherDto
}

@JvmInline
value class ApiKey(val key: String)

@JvmInline
value class BaseUrl(val url: String)


class NetworkDataSource(
    val baseUrl: BaseUrl,
    val apikey: ApiKey,
    ) : INetworkDataSource {

    private val requester by lazy { clientBuilder() }

    private val contentType = "application/json".toMediaType()

    private fun clientBuilder() : WhetherApi{

        val json = Json {
            ignoreUnknownKeys = true
            isLenient = true
        }

        val httpClient = OkHttpClient.Builder().addInterceptor(injectApiKeyInterceptor).build()

        val retrofitBuilder: Retrofit.Builder = Retrofit.Builder()
            .baseUrl(baseUrl.url)
            .addConverterFactory( json.asConverterFactory(contentType))
            .client(httpClient)

        return retrofitBuilder.build().create(WhetherApi::class.java)
    }

    override suspend fun getWhetherFc(coordinates: String, days: Int): WhetherDto {
        return requester.getWhetherFC(
//            key = apikey.key,
            q = coordinates,
            days = days
        )
    }

    private val injectApiKeyInterceptor : Interceptor by lazy{
        Interceptor { chain ->
            val original = chain.request()
            val newUrl = original.url
                .newBuilder()
                .addQueryParameter("key", apikey.key)
                .build()
            val request = original.newBuilder().url(newUrl).build()
            chain.proceed(request)
        }
    }

}