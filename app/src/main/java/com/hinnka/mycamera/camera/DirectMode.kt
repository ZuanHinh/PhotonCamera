package com.hinnka.mycamera.camera

import com.hinnka.mycamera.video.VideoResolutionPreset

object DirectMode {
    fun forResolution(resolution: VideoResolutionPreset): Boolean =
        HuaweiFix.enabled() && resolution == VideoResolutionPreset.UHD_2160P

    fun appliesTo(width: Int, height: Int): Boolean =
        HuaweiFix.enabled() && maxOf(width, height) >= 3840
}
