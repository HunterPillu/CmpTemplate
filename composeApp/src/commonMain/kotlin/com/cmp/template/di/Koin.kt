package com.cmp.template.di

import com.cmp.template.data.local.AppDatabase
import com.cmp.template.data.remote.ApiService
import com.cmp.template.data.repository.UserRepository
import com.cmp.template.ui.login.LoginViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(commonModule(), platformModule())
    }

// called by iOS etc
fun initKoin() = initKoin {}

fun commonModule() = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    useAlternativeNames = false
                })
            }
        }
    }
    single { ApiService(get()) }
    single { UserRepository(get(), get()) }
    
    // ViewModels
    factory { LoginViewModel(get()) }
}

expect fun platformModule(): Module
