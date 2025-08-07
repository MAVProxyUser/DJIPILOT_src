package com.dji.industry.pilot;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.dji.industry.pilot.utils.LauncherManager;
import dji.sdk.sdkmanager.DJISDKManager;

public class AoaActivity extends Activity {
    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(new View(this));
        if(!LauncherManager.gED) {
            UsbAttachedToLaunchActivityReceiver.init(this);
        }
        Log.d("AOA", "--------------AoaActivity onCreate-------------");
        Intent intent0 = this.getIntent();
        if(intent0 != null) {
            String s = intent0.getAction();
            if(("android.hardware.usb.action.USB_ACCESSORY_ATTACHED".equals(s)) || ("android.intent.action.MAIN".equals(s))) {
                Intent intent1 = new Intent();
                intent1.setAction(DJISDKManager.USB_ACCESSORY_ATTACHED);
                this.sendBroadcast(intent1);
                Log.d("AOA", "--------------sendBroadcast attachedIntent-------------");
            }
        }
        this.finish();
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }
}

