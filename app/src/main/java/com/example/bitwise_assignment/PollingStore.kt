package com.example.bitwise_assignment

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import org.json.JSONArray
import org.json.JSONObject
import java.util.Random

data class PollEntry(
    val kelas: String,        // X.1 - X.5 atau X A - XII B
    val berat: Float,         // kg
    val tinggi: Float,        // cm
    val ukuranBaju: String,   // S, M, L, XL
    val ukuranSepatu: Int     // 36 - 48
)

object PollingStore {

    val kelasList = listOf("X A", "X B", "XI A", "XI B", "XII A", "XII B")
    val bajuList = listOf("S", "M", "L", "XL")

    val entries = mutableStateListOf<PollEntry>()

    private const val PREFS_NAME = "polling_store_prefs"
    private const val KEY_ENTRIES_JSON = "poll_entries_json"
    private var appContext: Context? = null

    fun init(context: Context) {
        if (appContext == null) {
            appContext = context.applicationContext
        }
        loadFromPrefs()
    }

    private fun loadFromPrefs() {
        val ctx = appContext ?: return
        val prefs = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val jsonStr = prefs.getString(KEY_ENTRIES_JSON, null) ?: return
        if (jsonStr.isBlank()) return

        try {
            val array = JSONArray(jsonStr)
            val loaded = mutableListOf<PollEntry>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                loaded.add(
                    PollEntry(
                        kelas = obj.optString("kelas", "X A"),
                        berat = obj.optDouble("berat", 0.0).toFloat(),
                        tinggi = obj.optDouble("tinggi", 0.0).toFloat(),
                        ukuranBaju = obj.optString("ukuranBaju", "M"),
                        ukuranSepatu = obj.optInt("ukuranSepatu", 40)
                    )
                )
            }
            entries.clear()
            entries.addAll(loaded)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun saveToPrefs() {
        val ctx = appContext ?: return
        try {
            val array = JSONArray()
            for (e in entries) {
                val obj = JSONObject()
                obj.put("kelas", e.kelas)
                obj.put("berat", e.berat.toDouble())
                obj.put("tinggi", e.tinggi.toDouble())
                obj.put("ukuranBaju", e.ukuranBaju)
                obj.put("ukuranSepatu", e.ukuranSepatu)
                array.put(obj)
            }
            val prefs = ctx.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            prefs.edit().putString(KEY_ENTRIES_JSON, array.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun add(entry: PollEntry, context: Context? = null) {
        if (context != null && appContext == null) {
            appContext = context.applicationContext
        }
        entries.add(entry)
        saveToPrefs()
    }

    fun clearAll(context: Context? = null) {
        if (context != null && appContext == null) {
            appContext = context.applicationContext
        }
        entries.clear()
        saveToPrefs()
    }

    /** Data contoh supaya dashboard bisa langsung dicoba */
    fun seedDummy(context: Context? = null) {
        if (context != null && appContext == null) {
            appContext = context.applicationContext
        }
        val r = Random(7)
        repeat(32) {
            val k = kelasList[it % kelasList.size]
            val idx = kelasList.indexOf(k)
            entries.add(
                PollEntry(
                    kelas = k,
                    berat = 55f + idx * 2.5f + r.nextInt(8),
                    tinggi = 156f + idx * 3f + r.nextInt(8),
                    ukuranBaju = bajuList[(r.nextInt(10)).let { n ->
                        when { n < 2 -> 0; n < 6 -> 1; n < 9 -> 2; else -> 3 }
                    }],
                    ukuranSepatu = 39 + r.nextInt(7)
                )
            )
        }
        saveToPrefs()
    }
}
