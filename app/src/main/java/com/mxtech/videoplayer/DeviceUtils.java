package com.mxtech.videoplayer;

import android.annotation.TargetApi;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;

import com.mxtech.app.MXApplication;

public class DeviceUtils {
    public static int densityDpi;
    public static float dragMinimumPixel;
    public static float scaledDensity;
    public static boolean isTV;
    private static boolean _tvModeForced;
    private static final String TAG = "MX.DeviceUtils";

    static {
        App.context.getPackageManager();
        Resources res = App.context.getResources();
        DisplayMetrics disp = res.getDisplayMetrics();
//        onConfigurationChanged(res.getConfiguration());
        densityDpi = disp.densityDpi;
        dragMinimumPixel = (float) MeterToPixel(0.003d);
        density = disp.density;
        scaledDensity = disp.scaledDensity;
    }

    public static float density;



    public static double MeterToPixel(double meter) {
        return 39.3701d * meter * densityDpi;
    }

    public static float DIPToPixel(float dip) {
        return density * dip;
    }


    @TargetApi(8)
    public static final void showButtonBacklight(Window window, boolean on) {
        float value = on ? -1.0f : 0.0f;
        WindowManager.LayoutParams layout = window.getAttributes();
        if (layout.buttonBrightness != value) {
            layout.buttonBrightness = value;
            window.setAttributes(layout);
        }
    }

    public static double PixelToMeter(double pixel) {
        return pixel / (39.3701d * densityDpi);
    }

    public static float PixelToDIP(float pixel) {
        return pixel / density;
    }

    public static float PixelToSP(float pixel) {
        return pixel / scaledDensity;
    }

    public static float SPToPixel(float sp) {
        return scaledDensity * sp;
    }

    public static boolean getTVMode(Configuration config) {
        return Build.VERSION.SDK_INT >= 13 && (config.uiMode & 15) == 4;
    }


    public static void forceTVMode(boolean force) {
        _tvModeForced = force;
        if (force) {
            isTV = true;
        } else {
            isTV = getTVMode();
        }
    }

    public static boolean getTVMode() {
        return getTVMode(App.context.getResources().getConfiguration());
    }

    public static final void setBrightness(Window window, float brightness) {
        WindowManager.LayoutParams layout = window.getAttributes();
        if (layout.screenBrightness != brightness) {
            Log.v(TAG, "Brightness for " + window + ": " + layout.screenBrightness + " --> " + brightness);
            layout.screenBrightness = brightness;
            window.setAttributes(layout);
        }
    }

}
