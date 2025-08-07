package com.dji.industry.pilot.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

public class FullScreenBatteryView extends FrameLayout {
    private int fEB;
    private int gHB;
    private BroadcastReceiver gHC;
    ImageView mBatteryTipImg;
    TextView mBatteryTipTv;

    public FullScreenBatteryView(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    class com.dji.industry.pilot.view.FullScreenBatteryView.1 extends BroadcastReceiver {
        final FullScreenBatteryView gHD;

        com.dji.industry.pilot.view.FullScreenBatteryView.1() {
            FullScreenBatteryView.this = fullScreenBatteryView0;
            super();
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
            if("android.intent.action.BATTERY_CHANGED".equals(intent0.getAction())) {
                FullScreenBatteryView.this.Wwwwwwwwwwwwwwwwww(intent0);
            }
        }
    }

}

