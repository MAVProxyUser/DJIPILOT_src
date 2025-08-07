package com.dji.industry.pilot.flightbase.livevideo;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class FpvLivePanel_ViewBinding implements Unbinder {
    private View dEA;
    private FpvLivePanel dEy;
    private View dEz;

    public FpvLivePanel_ViewBinding(FpvLivePanel fpvLivePanel0) {
        this(fpvLivePanel0, fpvLivePanel0);
    }

    public FpvLivePanel_ViewBinding(FpvLivePanel fpvLivePanel0, View view0) {

        class com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel_ViewBinding.1 extends DebouncingOnClickListener {
            final FpvLivePanel dEB;
            final FpvLivePanel_ViewBinding dEC;

            com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel_ViewBinding.1(FpvLivePanel fpvLivePanel0) {
                FpvLivePanel_ViewBinding.this = fpvLivePanel_ViewBinding0;
                this.dEB = fpvLivePanel0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dEB.onClick(view0);
            }
        }


        class com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel_ViewBinding.2 extends DebouncingOnClickListener {
            final FpvLivePanel dEB;
            final FpvLivePanel_ViewBinding dEC;

            com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel_ViewBinding.2(FpvLivePanel fpvLivePanel0) {
                FpvLivePanel_ViewBinding.this = fpvLivePanel_ViewBinding0;
                this.dEB = fpvLivePanel0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FpvLivePanel fpvLivePanel0 = this.dEy;
        if(fpvLivePanel0 != null) {
            this.dEy = null;
            fpvLivePanel0.mIvZoomIn = null;
            fpvLivePanel0.mIvZoomOut = null;
            fpvLivePanel0.mVideoView = null;
            fpvLivePanel0.mTvCameraName = null;
            this.dEz.setOnClickListener(null);
            this.dEz = null;
            this.dEA.setOnClickListener(null);
            this.dEA = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

