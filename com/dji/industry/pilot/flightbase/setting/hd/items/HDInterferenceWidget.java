package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.dji.industry.pilot.domain.model.HDInterference;
import com.dji.industry.pilot.flightbase.setting.hd.items.sdr.SdrFreqView;

public class HDInterferenceWidget extends FrameLayout {
    private HDLbChannelInterferenceView dZL;
    private SdrFreqView dZM;
    private boolean dmJ;

    public HDInterferenceWidget(Context context0) {
    }

    public HDInterferenceWidget(Context context0, AttributeSet attributeSet0) {
    }

    public HDInterferenceWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
        this.removeAllViews();
        if(z) {
            this.dZL = new HDLbChannelInterferenceView(context0);
            this.dZM = null;
            this.addView(this.dZL);
            return;
        }
        this.dZM = new SdrFreqView(context0);
        this.dZL = null;
        this.addView(this.dZM);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDInterference[] arr_hDInterference) {
        if(arr_hDInterference != null && arr_hDInterference.length != 0) {
            HDInterference hDInterference0 = arr_hDInterference[0];
            if(this.dmJ != hDInterference0.apS()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), hDInterference0.apS());
                this.dmJ = hDInterference0.apS();
            }
            if(this.dmJ) {
                HDLbChannelInterferenceView hDLbChannelInterferenceView0 = this.dZL;
                if(hDLbChannelInterferenceView0 != null) {
                    hDLbChannelInterferenceView0.setChannels(arr_hDInterference);
                }
            }
        }
    }

    public void eB(boolean z) {
        HDLbChannelInterferenceView hDLbChannelInterferenceView0 = this.dZL;
        if(hDLbChannelInterferenceView0 != null) {
            hDLbChannelInterferenceView0.setChannelMode(((boolean)(((int)z) ^ 1)));
        }
    }

    public void oH(int v) {
    }
}

