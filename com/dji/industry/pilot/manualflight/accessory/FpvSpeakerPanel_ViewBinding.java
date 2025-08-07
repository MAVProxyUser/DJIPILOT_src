package com.dji.industry.pilot.manualflight.accessory;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class FpvSpeakerPanel_ViewBinding implements Unbinder {
    private FpvSpeakerPanel eVX;
    private View eVY;

    public FpvSpeakerPanel_ViewBinding(FpvSpeakerPanel fpvSpeakerPanel0) {
    }

    public FpvSpeakerPanel_ViewBinding(FpvSpeakerPanel fpvSpeakerPanel0, View view0) {

        class com.dji.industry.pilot.manualflight.accessory.FpvSpeakerPanel_ViewBinding.1 extends DebouncingOnClickListener {
            final FpvSpeakerPanel eVZ;
            final FpvSpeakerPanel_ViewBinding eWa;

            com.dji.industry.pilot.manualflight.accessory.FpvSpeakerPanel_ViewBinding.1(FpvSpeakerPanel fpvSpeakerPanel0) {
                FpvSpeakerPanel_ViewBinding.this = fpvSpeakerPanel_ViewBinding0;
                this.eVZ = fpvSpeakerPanel0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

