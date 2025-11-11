package com.rs.moscowweather.di

import com.rs.moscowweather.domain.IWhetherUseCase
import com.rs.moscowweather.domain.WhetherUseCases
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
interface UseCaseModule {
    @Binds
    fun bindUseCases(uc: WhetherUseCases): IWhetherUseCase
}