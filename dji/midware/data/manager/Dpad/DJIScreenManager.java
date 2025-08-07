package dji.midware.data.manager.Dpad;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import dji.midware.data.manager.P3.DataCameraEvent;

public class DJIScreenManager {
    class ScreenReceiver extends BroadcastReceiver {
        final DJIScreenManager kes;

        private ScreenReceiver(DJIScreenManager dJIScreenManager0) {
        }

        ScreenReceiver(DJIScreenManager dJIScreenManager0, dji.midware.data.manager.Dpad.DJIScreenManager.1 dJIScreenManager$10) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
            String s = intent0.getAction();
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("onReceive,action=");
            stringBuilder0.append(s);
            if("android.intent.action.SCREEN_ON".equals(s)) {
                DJIScreenManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kes, true);
                return;
            }
            if("android.intent.action.SCREEN_OFF".equals(s)) {
                DJIScreenManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kes, false);
            }
        }
    }

    private static final String TAG;
    private Activity kep;
    private ScreenReceiver keq;
    private boolean ker;

    public void Kkkkkkkkk(Activity activity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIScreenManager dJIScreenManager0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIScreenManager dJIScreenManager0, boolean z) {
    }

    private void eW(String s) {
    }

    public void onDestroy() {
    }

    public void onEvent3MainThread(DataCameraEvent dataCameraEvent0) {
    }

    private void qJ(boolean z) {
    }

    class dji.midware.data.manager.Dpad.DJIScreenManager.1 {
    }

}

