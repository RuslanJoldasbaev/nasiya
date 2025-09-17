package uz.shops.nasiyaforshops.utils

import android.content.SharedPreferences

class LocalStorage(preference: SharedPreferences) {

    var token by StringPreference(preference)

    var name by StringPreference(preference)

    var isLogin by BooleanPreference(preference, false)
}
