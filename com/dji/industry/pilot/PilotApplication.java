package com.dji.industry.pilot;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.dji.industry.pandora.utils.BackgroundUtil;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.utils.LauncherManager;

public class PilotApplication extends Application {
    public static long cso;
    private AppComponent csp;

    static {
    }

    private void Uj() {
    }

    @Override  // android.content.ContextWrapper
    protected void attachBaseContext(Context context0) {
    }

    public AppComponent getAppComponent() {
    }

    public boolean isLogin() {
    }

    @Override  // android.app.Application
    public void onCreate() {
        Log.i("Pilot-Application", "onCreate 1");
        super.onCreate();
        Log.i("Pilot-Application", "onCreate 2");
        this.registerActivityLifecycleCallbacks(BackgroundUtil.getInstance().TK());
        this.Uj();
        LauncherManager.tooSimple(this);
    }
}

