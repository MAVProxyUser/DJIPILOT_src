package com.dji.industry.pilot;

import android.app.Activity;
import android.os.Bundle;

public class LauncherActivity extends Activity {
    private static final String TAG;
    public static final String csm;
    private static boolean csn;

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    public void onEventFinishLauncher(Boolean boolean0) {
    }

    @Override  // android.app.Activity
    protected void onStart() {
        super.onStart();
        LauncherActivity.csn = true;
    }
}

