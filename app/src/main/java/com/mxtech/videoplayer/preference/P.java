package com.mxtech.videoplayer.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;


import com.mxtech.videoplayer.App;
import com.mxtech.videoplayer.DeviceUtils;
import com.mxtech.videoplayer.L;
import com.mxtech.videoplayer.R;

import java.io.File;
import java.util.TreeMap;

public class P {

    public static float screenBrightness;
    public static boolean screenBrightnessAuto;
    public static boolean syncSystemVolume;
    public static int localVolume;
    public static int overVolume;
    public static boolean volumeBoost;
    private static long _volumePanelShowTime = 0;

    public static void init(Context context) {
        OrderedSharedPreferences prefs = App.prefs;
//        Resources res = context.getResources();
//        log_opensubtitles = App.prefs.getBoolean(Key.LOG_OPENSUBTITLES, App.DEBUG);
//        httpUserAgent = getHttpUserAgent();
//        playerBackToList = App.prefs.getBoolean(Key.BACK_TO_LIST, false);
//        shuffle = App.prefs.getBoolean(Key.SHUFFLE, false);
//        playerLooping = App.prefs.getInt(Key.LOOP, 0);
//        loadSortingRules();
//        list_fields = getListDisplayFields();
//        list_draw_playtime_over_thumbnail = prefs.getBoolean(Key.LIST_DRAW_PLAYTIME_OVER_THUMBNAIL, true);
//        updateDispDuration();
//        list_view = prefs.getInt(Key.LIST_VIEW, 1);
//        list_background_load_thumbnail = SysInfo.isFast();
//        list_selection_mode = prefs.getBoolean(Key.LIST_SELECTION_MODE, false);
//        list_last_media_typeface = prefs.getInt(Key.LIST_LAST_MEDIA_TYPEFACE, 0);
//        updateListRefreshMethods();
//        allowEditing = App.prefs.getBoolean(Key.ALLOW_EDITS, true);
//        newTaggedPeriodMs = getNewTaggedPeriod();
//        deleteSubtitleFilesTogether = App.prefs.getBoolean(Key.DELETE_SUBTITLE_FILES_TOGETHER, true);
//        audioRampUp = getAudioRampUp();
//        scrollDownToLastMedia = App.prefs.getBoolean(Key.SCROLL_DOWN_TO_LAST_MEDIA, false);
//        respectMediaButtons = prefs.getBoolean(Key.MEDIA_BUTTONS, true);
//        prevnext_to_rewff = prefs.getBoolean(Key.PREVNEXT_TO_REWFF, false);
//        toggleOnMediaPlayButton = prefs.getBoolean(Key.TOGGLE_ON_MEDIA_PLAY_BUTTON, false);
//        initDelegateNames(context.getApplicationContext());
//        if (Build.VERSION.SDK_INT >= 11) {
//            interfaceHardwareAcceleration = prefs.getBoolean(Key.INTERFACE_HW_ACCEL, true);
//        } else {
//            interfaceHardwareAcceleration = false;
//        }
//        setUseAsAudioPlayer(isAudioPlayer());
//        cacheThumbnail = prefs.getBoolean(Key.CACHE_THUMBNAIL, true);
//        MAX_BOTTOM_PADDING = (((int) DeviceUtils.PixelToDIP((DeviceUtils.smallestPixels * 2) / 5)) / 10) * 10;
//        isFlyme = Build.DISPLAY.startsWith("Flyme");
//        updateSubtitleFolder();
//        defaultSubTextSize = getDefaultSubTextSize(res);
//        subtitleScale = prefs.getFloat(Key.SUBTITLE_SCALE, 1.0f);
        screenBrightnessAuto = prefs.getBoolean(Key.SCREEN_BRIGHTNESS_AUTO, false);
        screenBrightness = prefs.getFloat(Key.SCREEN_BRIGHTNESS, 0.5f);
        volumeBoost = isVolumeBoostEnabled();
        if (volumeBoost) {
            overVolume = prefs.getInt(Key.OVER_VOLUME, 0);
        }
        updateSyncSystemVolume();
//        updateDefaultAudioOffset();
//        updateBluetoothAudioOffset();
//        videoZoomLimited = getVideoZoomLimited();
//        quickZoom = prefs.getBoolean(Key.QUICK_ZOOM, true);
//        if (DeviceUtils.isTV) {
//            screenOrientation = 10;
//        } else {
//            screenOrientation = prefs.getInt(Key.SCREEN_ORIENTATION, SCREEN_ORIENTATION_MATCH_VIDEO);
//        }
//        autoSelectSubtitle = prefs.getBoolean(Key.SUBTITLE_AUTOLOAD, true);
//        subtitle_force_ltr = getSubtitleForceLtr();
//        subtitleTextColor = prefs.getInt(Key.SUBTITLE_TEXT_COLOR, -1);
//        subtitleBorderColor = prefs.getInt(Key.SUBTITLE_BORDER_COLOR, ViewCompat.MEASURED_STATE_MASK);
//        subtitleFontNameOrPath = prefs.getString(Key.SUBTITLE_FONT_NAME, null);
//        subtitleTypefaceStyle = prefs.getInt(Key.SUBTITLE_FONT_STYLE, 1);
//        subtitleAlignment = prefs.getInt(Key.SUBTITLE_ALIGNMENT, 1);
//        if (prefs.contains(Key.SUBTITLE_BKCOLOR)) {
//            subtitleBkColor = prefs.getInt(Key.SUBTITLE_BKCOLOR, 0);
//        } else {
//            subtitleBkColor = res.getColor(R.color.default_subtitle_bkcolor);
//        }
//        subtitleBkColorEnabled = Color.alpha(subtitleBkColor) != 0 && prefs.getBoolean(Key.SUBTITLE_BKCOLOR_ENABLED, false);
//        subtitleBottomPaddingDp = getSubtitleBottomPaddingDp();
//        elapsedTimeShowAlways = prefs.getBoolean(Key.ELAPSED_TIME_SHOW_ALWAYS, false);
//        softAudio = prefs.getBoolean(Key.SOFTWARE_AUDIO, false);
//        softAudioLocal = prefs.getBoolean(Key.SOFTWARE_AUDIO_LOCAL, false);
//        softAudioNetwork = prefs.getBoolean(Key.SOFTWARE_AUDIO_NETWORK, false);
//        setSubtitleCharset(prefs.getString(Key.SUBTITLE_CHARSET, ""));
//        updateImproveSSARendering();
//        seekPreviews = getSeekPreviews();
//        seekPreviewsNetwork = prefs.getInt(Key.SEEK_PREVIEWS_NETWORK, 2);
//        hwAudioTrackSelectable = getHWAudioTrackSelectable();
//        if (prefs.getInt(Key.SCAN_ROOTS_VERSION, 0) != Build.VERSION.SDK_INT) {
//            SharedPreferences.Editor editor = prefs.edit();
//            editor.remove(Key.SCAN_ROOTS);
//            editor.putInt(Key.SCAN_ROOTS_VERSION, Build.VERSION.SDK_INT);
//            AppUtils.apply(editor);
//        }
//        String roots = prefs.getString(Key.SCAN_ROOTS, null);
//        if (roots == null) {
//            scanRoots = getDefaultScanRoots();
//        } else {
//            String[] rootPathsEncoded = roots.split(File.pathSeparator);
//            scanRoots = new TreeMap(FileUtils.CASE_INSENSITIVE_ORDER);
//            for (String encodedPath : rootPathsEncoded) {
//                int len = encodedPath.length();
//                if (len > 0) {
//                    boolean visible = encodedPath.charAt(0) != '!';
//                    if (!visible) {
//                        encodedPath = encodedPath.substring(1);
//                    }
//                    scanRoots.put(new File(Uri.decode(encodedPath)), Boolean.valueOf(visible));
//                }
//            }
//        }
//        respectNomedia = prefs.getBoolean(Key.RESPECT_NOMEDIA, true);
//        showHidden = prefs.getBoolean(Key.SHOW_HIDDEN, false);
//        playbackTouchAction = prefs.getInt(Key.PLAYBACK_TOUCH_ACTION, 2);
//        playbackKeyUpdownAction = prefs.getInt(Key.PLAYBACK_KEY_UPDOWN_ACTION, 1);
//        playbackWheelAction = prefs.getInt(Key.PLAYBACK_WHEEL_ACTION, 0);
//        rememberPlaybackSelections = prefs.getBoolean(Key.REMEMBER_SELECTIONS, true);
//        initVideoExtensionList();
//        loadUIConfig();
//        interfaceAutoHide = prefs.getBoolean(Key.INTERFACE_AUTO_HIDE, true);
//        _interfaceAutoHideDelay = prefs.getInt(Key.INTERFACE_AUTO_HIDE_DELAY, 2000);
//        showInterfaceAtTheStartup = getShowInterfaceAtTheStartup();
//        updatePreferredAudioLocales();
//        updatePreferredSubtitleLocales();
//        App.prefs.registerOnSharedPreferenceChangeListener(_changeListener);
    }


    public static float getBrightness() {
        if (screenBrightnessAuto) {
            return -1.0f;
        }
        return screenBrightness;
    }

    public static int getVolume() {
        int volume = syncSystemVolume ? L.audioManager.getStreamVolume(3) : localVolume;
        if (volume < L.maxAudioVolumeLevel) {
            return volume;
        }
        return L.maxAudioVolumeLevel + overVolume;
    }

    public static void updateSyncSystemVolume() {
        boolean z = true;
        syncSystemVolume = (DeviceUtils.isTV || !App.prefs.getBoolean(Key.SYNC_SYSTEM_VOLUME, true)) ? false : false;
        if (!syncSystemVolume) {
            loadLocalVolume();
        }
    }


    public static boolean getTVMode() {
        return App.prefs.contains(Key.TV_MODE) ? App.prefs.getBoolean(Key.TV_MODE, false) : App.context.getResources().getBoolean(R.bool.default_tv_mode);
    }
    private static boolean isVolumeBoostEnabled() {
        return App.prefs.contains(Key.VOLUME_BOOST) ? App.prefs.getBoolean(Key.VOLUME_BOOST, true) : App.context.getResources().getBoolean(R.bool.default_volume_boost);
    }

    private static void loadLocalVolume() {
        localVolume = App.prefs.getInt(Key.LOCAL_VOLUME, -1);
        if (localVolume < 0 || localVolume > L.maxAudioVolumeLevel) {
            localVolume = L.maxAudioVolumeLevel;
        }
    }

    public static boolean getHeadsetShowSystemVolumeUI() {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        return App.prefs.getBoolean(Key.HEADSET_SHOW_SYSTEM_VOLUME_UI, true);
    }

    public static void updateVolumePanelShowTime() {
        _volumePanelShowTime = SystemClock.uptimeMillis();
    }




}
