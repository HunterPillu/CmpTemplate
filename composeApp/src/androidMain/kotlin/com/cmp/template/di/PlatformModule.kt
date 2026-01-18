package com.cmp.template.di

import com.cmp.template.data.local.AppDatabase
import com.cmp.template.data.local.getDatabaseBuilder
import org.koin.dsl.module

actual fun platformModule() = module {
    single { getDatabaseBuilder(get()).build() }
    single { get<AppDatabase>().userDao() }
}
