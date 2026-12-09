package dApp.binance.Trading.arfu

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type

class OfflineQueueHelper(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("OfflineQueue", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val listType: Type = object : TypeToken<List<OfflineItem>>() {}.type

    data class OfflineItem(
        val id: Long,
        val type: String,
        val text: String,
        val bank: String,
        val timestamp: Long
    )

    fun save(item: OfflineItem) {
        val list = loadAll().toMutableList()
        val newItem = item.copy(id = System.currentTimeMillis())
        list.add(newItem)
        prefs.edit().putString("queue", gson.toJson(list)).apply()
    }

    fun loadAll(): List<OfflineItem> {
        val json = prefs.getString("queue", "") ?: return emptyList()
        return gson.fromJson(json, listType) ?: emptyList()
    }

    fun clear() {
        prefs.edit().remove("queue").apply()
    }

    fun remove(id: Long) {
        val list = loadAll().filter { it.id != id }
        prefs.edit().putString("queue", gson.toJson(list)).apply()
    }
}
