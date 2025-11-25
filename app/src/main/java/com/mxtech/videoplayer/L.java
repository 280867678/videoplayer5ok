package com.mxtech.videoplayer;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;

import com.mxtech.videoplayer.preference.P;

public final class L {

    public static int THUMB_HEIGHT;
    public static int THUMB_WIDTH;
    public static final StringBuilder sb = new StringBuilder();
    public static KeyguardManager keyguardManager;
    public static AudioManager audioManager;
    public static int maxAudioVolumeLevel;
    public static int maxVolumeDisplayLevel;
    public static int mode;
    public static int volumeIncrementBy;

    public static void init(Context context, int mode2) {
        Resources res = context.getResources();
        THUMB_WIDTH = res.getDimensionPixelSize(R.dimen.thumb_width);
        THUMB_HEIGHT = res.getDimensionPixelSize(R.dimen.thumb_height);
        keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        audioManager = (AudioManager) context.getSystemService("audio");
        maxAudioVolumeLevel = audioManager.getStreamMaxVolume(3);
        if (maxAudioVolumeLevel > 40) {
            int bestBy = 1;
            int bestLevel = maxAudioVolumeLevel;
            for (int by = maxAudioVolumeLevel / 20; by > 0; by--) {
                if (maxAudioVolumeLevel % by == 0) {
                    int level = maxAudioVolumeLevel / by;
                    if (level > 40) {
                        break;
                    }
                    bestBy = by;
                    bestLevel = level;
                }
            }
            maxVolumeDisplayLevel = bestLevel;
            volumeIncrementBy = bestBy;
        } else {
            maxVolumeDisplayLevel = maxAudioVolumeLevel;
            volumeIncrementBy = 1;
        }
        mode = mode2;


        P.init(context);
    }

}
