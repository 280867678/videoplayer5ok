package com.mxtech.videoplayer;

import android.app.Application;
import android.content.Context;
import android.os.Handler;

import com.mxtech.app.MXApplication;
import com.mxtech.videoplayer.preference.P;

public  class App extends MXApplication {
    public static String TAG = "MX/J";
    public static Handler handler;

    public static Context context;
    @Override
    public void onCreate() {
        super.onCreate();
        context= this;
        handler = new Handler();
        L.init(this, 100);

        if (!DeviceUtils.getTVMode(getResources().getConfiguration())) {
            boolean forceTVMode = P.getTVMode();
            if (forceTVMode) {
                DeviceUtils.forceTVMode(true);
            }
        }



    }
}
