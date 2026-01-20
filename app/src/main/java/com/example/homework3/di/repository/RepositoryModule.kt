package com.example.homework3.di.repository

import com.example.homework3.data.local.DatastoreManagerImpl
import com.example.homework3.data.repository.category.CategoryRepositoryImpl
import com.example.homework3.data.repository.clothing.ClothingRepositoryImpl
import com.example.homework3.data.repository.login.LogInRepositoryImpl
import com.example.homework3.data.repository.register.RegisterRepositoryImpl
import com.example.homework3.data.repository.token.AuthRepositoryImpl
import com.example.homework3.domain.repository.category.CategoryRepository
import com.example.homework3.domain.repository.clothing.ClothingRepository
import com.example.homework3.domain.repository.datastore.DatastoreRepository
import com.example.homework3.domain.repository.login.LogInRepository
import com.example.homework3.domain.repository.register.RegisterRepository
import com.example.homework3.domain.repository.token.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindLogInRepository(logInRepoImpl: LogInRepositoryImpl): LogInRepository

    @Binds
    @Singleton
    abstract fun bindRegisterRepository(registerRepoImpl: RegisterRepositoryImpl): RegisterRepository

    @Binds
    @Singleton
    abstract fun bindClothingRepository(clothingRepositoryImpl: ClothingRepositoryImpl): ClothingRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(categoryRepositoryImpl: CategoryRepositoryImpl): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindDatastoreRepository(datastoreRepositoryImpl: DatastoreManagerImpl): DatastoreRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository
}