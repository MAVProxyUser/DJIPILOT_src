package com.dji.industry.pilot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.utils.LauncherManager;
import dji.sdk.sdkmanager.DJISDKManager;

public class UsbAttachedToLaunchActivityReceiver extends BroadcastReceiver {
    private static UsbAttachedToLaunchActivityReceiver csr;

    public static void init(Context context0) {
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        String s = intent0.getAction();
        if((DJISDKManager.USB_ACCESSORY_ATTACHED.equals(s)) && !LauncherManager.gED && UsbAttachedToLaunchActivityReceiver.csr != null) {
            Intent intent1 = new Intent(context0, LauncherActivity.class);
            intent1.setFlags(0x10008000);
            intent1.putExtra("reinit_changelanguage", true);
            context0.startActivity(intent1);
            try {
                context0.unregisterReceiver(UsbAttachedToLaunchActivityReceiver.csr);
                UsbAttachedToLaunchActivityReceiver.csr = null;
            }
            catch(IllegalArgumentException unused_ex) {
                LogUtil.saveLog("UsbAttachedToLaunchActivityReceiver", "unregisterReceiver usbAttachedReceiver exception---");
            }
            return;
        }
    }
}

