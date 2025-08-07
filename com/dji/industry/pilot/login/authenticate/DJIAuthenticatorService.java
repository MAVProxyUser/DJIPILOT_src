package com.dji.industry.pilot.login.authenticate;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class DJIAuthenticatorService extends Service {
    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
        return new DJIAccountAuthenticator(this).getIBinder();
    }
}

