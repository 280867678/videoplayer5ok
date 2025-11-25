package com.mxtech.app;

import android.app.Application;
import android.preference.PreferenceManager;

import com.mxtech.videoplayer.preference.OrderedSharedPreferences;

public class MXApplication extends Application {
    public static OrderedSharedPreferences prefs;

    @Override
    public void onCreate() {
        super.onCreate();
        if (prefs == null) {
            prefs = new OrderedSharedPreferences(PreferenceManager.getDefaultSharedPreferences(this));
        }
    }
}
