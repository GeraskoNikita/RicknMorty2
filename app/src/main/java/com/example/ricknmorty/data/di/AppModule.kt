package com.example.ricknmorty.data.di

import com.example.ricknmorty.data.data_source.createHttpLoggingInterceptor
import com.example.ricknmorty.data.data_source.createOkHttpClient
import com.example.ricknmorty.data.data_source.createRetrofit
import com.example.ricknmorty.data.data_source.provideJsonConverterFactory
import com.example.ricknmorty.data.datasource.RickAndMortyAPI

import com.example.ricknmorty.data.repository.CharacterRepositoryImpl
import com.example.ricknmorty.domain.repository.CharacterRepository
import com.example.ricknmorty.domain.usecase.GetCharacterUseCase
import com.example.ricknmorty.presentation.view_model.MainViewModel
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory



val dataModule = module {



single { provideJsonConverterFactory() }
    single { createHttpLoggingInterceptor() }

    single { createOkHttpClient(get()) }

    single { createRetrofit(get(), get ()) }

    single<RickAndMortyAPI> {
        get<Retrofit>().create(RickAndMortyAPI::class.java)
    }
    single<CharacterRepository> { CharacterRepositoryImpl(get()) }
}

val domainModule = module {
    factory { GetCharacterUseCase(get()) }
}

val presentationModule = module {
    viewModel { MainViewModel(get()) }
}
