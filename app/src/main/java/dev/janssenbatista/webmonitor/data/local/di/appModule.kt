package dev.janssenbatista.webmonitor.data.local.di

import dev.janssenbatista.webmonitor.data.local.ApplicationDatabase
import dev.janssenbatista.webmonitor.data.local.RoomUserRepository
import dev.janssenbatista.webmonitor.data.local.UserDao
import dev.janssenbatista.webmonitor.data.local.UserRepository
import dev.janssenbatista.webmonitor.ui.MainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { ApplicationDatabase.getDatabase(get()) }

    single {
        val database = get<ApplicationDatabase>()
        database.userDao()
    }

    single {
        val userDao = get<UserDao>()
        RoomUserRepository(userDao)
    }

    single<UserRepository> { RoomUserRepository(get()) }

    viewModel {
        MainViewModel(get<RoomUserRepository>())
    }
}
