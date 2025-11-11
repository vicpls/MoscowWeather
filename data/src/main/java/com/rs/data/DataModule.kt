package com.rs.data

import com.rs.data.source.INetworkDataSource
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideFcRepo(
        source: INetworkDataSource,
        @IoDispatcher dispatcher: CoroutineDispatcher
    ) = WhetherFcRepo(source, dispatcher)

    @Module
    @InstallIn(SingletonComponent::class)
    interface Bindigs {
        @Binds
        fun bindDataRepo(wfr: WhetherFcRepo): IWhetherFcRepo
        @Binds
        fun bindResourseRepo(rr: ResourceRepo): IResourceRepo
        @Binds
        fun bindCoordinatProvider(cp: CoordinatsProvider): ICoordinatsProvider
    }
}