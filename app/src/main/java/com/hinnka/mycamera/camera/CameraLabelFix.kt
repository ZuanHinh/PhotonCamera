package com.hinnka.mycamera.camera

object CameraLabelFix {
    private const val ULTRAWIDE_MM = 14f

    fun adjust(computed: Float, isBack: Boolean): Float =
        if (HuaweiFix.enabled() && isBack && computed in 8f..13f) ULTRAWIDE_MM else computed
}
