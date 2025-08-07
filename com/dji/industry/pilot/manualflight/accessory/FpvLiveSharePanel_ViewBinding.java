package com.dji.industry.pilot.manualflight.accessory;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class FpvLiveSharePanel_ViewBinding implements Unbinder {
    private FpvLiveSharePanel eVM;
    private View eVN;
    private View eVO;

    public FpvLiveSharePanel_ViewBinding(FpvLiveSharePanel fpvLiveSharePanel0) {
    }

    public FpvLiveSharePanel_ViewBinding(FpvLiveSharePanel fpvLiveSharePanel0, View view0) {

        class com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel_ViewBinding.1 extends DebouncingOnClickListener {
            final FpvLiveSharePanel eVP;
            final FpvLiveSharePanel_ViewBinding eVQ;

            com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel_ViewBinding.1(FpvLiveSharePanel_ViewBinding fpvLiveSharePanel_ViewBinding0, FpvLiveSharePanel fpvLiveSharePanel0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eVP.onClickButton(view0);
            }
        }


        class com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel_ViewBinding.2 extends DebouncingOnClickListener {
            final FpvLiveSharePanel eVP;
            final FpvLiveSharePanel_ViewBinding eVQ;

            com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel_ViewBinding.2(FpvLiveSharePanel_ViewBinding fpvLiveSharePanel_ViewBinding0, FpvLiveSharePanel fpvLiveSharePanel0) {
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

