package com.example.mobappassingnment2;

import android.app.Application;
import android.content.Context;

public class App extends Application {
    private static App instance;

    public void onCreate() {
        super.onCreate();
        instance = this;
    }

    public static Context getContext() {
        return instance.getApplicationContext();
    }
}
