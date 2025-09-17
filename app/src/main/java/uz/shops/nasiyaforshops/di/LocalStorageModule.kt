package uz.shops.nasiyaforshops.di

import android.content.Context
import android.content.SharedPreferences
import org.koin.dsl.module
import uz.shops.nasiyaforshops.utils.LocalStorage

val localStorageModule = module {
    single<LocalStorage> {
        val pref = getSharedPreference(context = get())
        LocalStorage(preference = pref)
    }

}

fun getSharedPreference(context: Context): SharedPreferences {
    return context.getSharedPreferences("localstorage", Context.MODE_PRIVATE)
}