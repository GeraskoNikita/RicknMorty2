package com.example.ricknmorty.data.data_source

import com.example.ricknmorty.data.datasource.RickAndMortyAPI
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit
import  org.koin.core.context.GlobalContext.get
import retrofit2.Converter


private const val BASE_URL = "https://rickandmortyapi.com/api/"


fun provideJsonConverterFactory(): Converter.Factory {
    val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }
    return json.asConverterFactory("application/json".toMediaType())
}

fun createRetrofit(
    client: OkHttpClient,
    json: Converter.Factory
) : Retrofit {
    return Retrofit.Builder()
        .client(client)
        .baseUrl(BASE_URL)
        .addConverterFactory(json)
        .build().apply { create(RickAndMortyAPI::class.java) }

}
fun createOkHttpClient(
    interceptor: HttpLoggingInterceptor,

): OkHttpClient{
    return OkHttpClient.Builder()
        .addInterceptor(interceptor)
        .connectTimeout(timeout = 15, unit = TimeUnit.SECONDS)
        .readTimeout(timeout = 30, unit = TimeUnit.SECONDS)
        .writeTimeout(timeout = 30, unit = TimeUnit.SECONDS)
        .callTimeout(timeout = 45, unit = TimeUnit.SECONDS)
        .build()


}
fun createHttpLoggingInterceptor(): HttpLoggingInterceptor{
    return HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
}