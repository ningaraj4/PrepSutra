package com.example.prepsutra.data.local.converters

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MapConverter {
    
    @TypeConverter
    fun fromStringIntMap(value: Map<String, Int>): String {
        return Gson().toJson(value)
    }
    
    @TypeConverter
    fun toStringIntMap(value: String): Map<String, Int> {
        return try {
            Gson().fromJson<Map<String, Int>>(
                value,
                object : TypeToken<Map<String, Int>>() {}.type
            ) ?: emptyMap()
        } catch (e: Exception) {
            emptyMap()
        }
    }
}
