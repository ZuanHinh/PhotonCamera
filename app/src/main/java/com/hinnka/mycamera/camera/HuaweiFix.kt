package com.hinnka.mycamera.camera

import android.content.Context
import com.hinnka.mycamera.MyCameraApplication

object HuaweiFix {
    private const val PREFS = "photon_compat"
    private const val KEY = "huawei_fix"

    fun isHuawei(): Boolean {
        val maker = android.os.Build.MANUFACTURER
        return maker.equals("HUAWEI", true) || maker.equals("HONOR", true)
    }

    fun get(context: Context): Int =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getInt(KEY, 0)

    fun set(context: Context, value: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putInt(KEY, value).apply()
    }

    fun enabled(): Boolean = try {
        get(MyCameraApplication.instance) == 1
    } catch (_: Throwable) {
        false
    }
}
