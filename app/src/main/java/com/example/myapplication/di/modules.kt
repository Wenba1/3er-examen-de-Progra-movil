package com.example.myapplication.di

import com.example.myapplication.features.maintenance.data.MaintenanceDataStore
import com.example.myapplication.features.maintenance.data.MaintenanceRepository
import com.example.myapplication.features.maintenance.presentation.MaintenanceViewModel

import com.example.myapplication.features.time.data.datasource.TimeLocalDataSource
import com.example.myapplication.features.time.data.datasource.TimeRemoteDataSource
import com.example.myapplication.features.time.data.repository.TimeRepository
import com.example.myapplication.features.time.domain.repository.ITimeRepository
import com.example.myapplication.features.time.domain.usecases.GetSyncedTimeUseCase
import com.example.myapplication.features.time.presentation.TimeViewModel

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import okhttp3.OkHttpClient
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {

    // -------------------------
    // NETWORK (solo si te sirve)
    // -------------------------
    single {
        OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    // Ejemplo: Retrofit Github (quiere decir que usas en otros módulos)
    single {
        Retrofit.Builder()
            .baseUrl("https://api.github.com/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single { MaintenanceDataStore(get()) }
    single { FirebaseRemoteConfig.getInstance() }
    single { MaintenanceRepository(get(), get()) }
    viewModel { MaintenanceViewModel(get()) }

    single { TimeRemoteDataSource() }
    single { TimeLocalDataSource(get()) }
    single<ITimeRepository> { TimeRepository(get(), get()) }
    single { GetSyncedTimeUseCase(get()) }
    viewModel { TimeViewModel(get()) }
}
