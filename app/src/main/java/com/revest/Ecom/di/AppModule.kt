package com.revest.Ecom.di

import com.revest.Ecom.data.data_sources.local.ProductLocalCache
import com.revest.Ecom.data.data_sources.remote.ApiClient
import com.revest.Ecom.data.repository.ProductRepositoryImpl
import com.revest.Ecom.domain.repository.ProductRepository
import com.revest.Ecom.domain.usecase.GetProductsUseCase
import com.revest.Ecom.domain.usecase.SearchProductsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiClient(): ApiClient = ApiClient()

    @Provides
    @Singleton
    fun provideProductLocalCache(): ProductLocalCache = ProductLocalCache()

    @Provides
    @Singleton
    fun provideProductRepository(
        apiClient: ApiClient,
        cache: ProductLocalCache
    ): ProductRepository = ProductRepositoryImpl(apiClient, cache)

    @Provides
    @Singleton
    fun provideGetProductsUseCase(repository: ProductRepository): GetProductsUseCase =
        GetProductsUseCase(repository)

    @Provides
    @Singleton
    fun provideSearchProductsUseCase(repository: ProductRepository): SearchProductsUseCase =
        SearchProductsUseCase(repository)
}
