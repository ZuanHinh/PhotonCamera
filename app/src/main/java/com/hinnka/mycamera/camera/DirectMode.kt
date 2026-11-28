package com.hinnka.mycamera.camera

import android.content.Context
import com.hinnka.mycamera.MyCameraApplication
import com.hinnka.mycamera.video.VideoResolutionPreset

object DirectMode {
    private const val PREFS = "photon_compat"
    private const val KEY = "direct_4k"

    fun isHuawei(): Boolean {
        val maker = android.os.Build.MANUFACTURER
        return maker.equals("HUAWEI", true) || maker.equals("HONOR", true)
    }

    fun getEnabled(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(KEY, false)

    fun setEnabled(context: Context, value: Boolean) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(KEY, value).apply()
    }

    fun enabled(): Boolean = try {
        isHuawei() && getEnabled(MyCameraApplication.instance)
    } catch (_: Throwable) {
        false
    }

    fun forResolution(resolution: VideoResolutionPreset): Boolean =
        enabled() && resolution == VideoResolutionPreset.UHD_2160P

    fun appliesTo(width: Int, height: Int): Boolean =
        enabled() && maxOf(width, height) >= 3840
}
