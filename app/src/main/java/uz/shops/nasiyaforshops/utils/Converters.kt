package uz.shops.nasiyaforshops.utils

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.*

class Converters {

    @TypeConverter
    fun listOfImageUrlToString(listOfImageUrl: List<Any>): String {
        return Gson().toJson(listOfImageUrl).toString()
    }

    @TypeConverter
    fun stringToListOfImageUrl(value: String?): List<Any> {
        if (value == null) return Collections.emptyList()
        val listOfImageUrl = object : TypeToken<MutableList<Any>>() {}.type
        return Gson().fromJson(value, listOfImageUrl)
    }

}