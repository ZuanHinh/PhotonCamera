package com.hinnka.mycamera.camera

import android.content.Context
import com.hinnka.mycamera.MyCameraApplication
import com.hinnka.mycamera.video.VideoResolutionPreset

object DirectMode {
    private const val PREFS = "photon_compat"
    private const val KEY_MODE = "direct_mode"
    private const val KEY_OLD = "direct_4k"

    fun isHuawei(): Boolean {
        val maker = android.os.Build.MANUFACTURER
        return maker.equals("HUAWEI", true) || maker.equals("HONOR", true)
    }

    fun getMode(context: Context): Int {
        val p = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (p.contains(KEY_MODE)) return p.getInt(KEY_MODE, 0)
        return if (p.getBoolean(KEY_OLD, false)) 1 else 0
    }

    fun setMode(context: Context, mode: Int) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putInt(KEY_MODE, mode).apply()
    }

    private fun mode(): Int = try {
        getMode(MyCameraApplication.instance)
    } catch (_: Throwable) {
        0
    }

    fun forResolution(resolution: VideoResolutionPreset): Boolean = when (mode()) {
        2 -> true
        1 -> resolution == VideoResolutionPreset.UHD_2160P
        else -> false
    }

    fun appliesTo(width: Int, height: Int): Boolean = when (mode()) {
        2 -> true
        1 -> maxOf(width, height) >= 3840
        else -> false
    }
}
