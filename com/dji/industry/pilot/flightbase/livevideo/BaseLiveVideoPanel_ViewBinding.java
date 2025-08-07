package com.dji.industry.pilot.flightbase.livevideo;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class BaseLiveVideoPanel_ViewBinding implements Unbinder {
    private BaseLiveVideoPanel dDv;
    private View dDw;
    private View dDx;
    private View dDy;

    public BaseLiveVideoPanel_ViewBinding(BaseLiveVideoPanel baseLiveVideoPanel0) {
        this(baseLiveVideoPanel0, baseLiveVideoPanel0);
    }

    public BaseLiveVideoPanel_ViewBinding(BaseLiveVideoPanel baseLiveVideoPanel0, View view0) {
        this.dDv = baseLiveVideoPanel0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A071C, "field \'mIvToSelectVideo\' and method \'onClick\'");  // id:live_video_iv_to_select_video
        baseLiveVideoPanel0.mIvToSelectVideo = (ImageView)Utils.castView(view1, 0x7F0A071C, "field \'mIvToSelectVideo\'", ImageView.class);  // id:live_video_iv_to_select_video
        this.dDw = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(baseLiveVideoPanel0) {
            final BaseLiveVideoPanel_ViewBinding dDA;
            final BaseLiveVideoPanel dDz;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A071B, "field \'mIvToMinimize\' and method \'requestChangedViewState\'");  // id:live_video_iv_toMinimize
        baseLiveVideoPanel0.mIvToMinimize = (ImageView)Utils.castView(view2, 0x7F0A071B, "field \'mIvToMinimize\'", ImageView.class);  // id:live_video_iv_toMinimize
        this.dDx = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(baseLiveVideoPanel0) {
            final BaseLiveVideoPanel_ViewBinding dDA;
            final BaseLiveVideoPanel dDz;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dDz.requestChangedViewState();
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A047E, "field \'mIvToMedium\' and method \'requestChangedViewState\'");  // id:fpv_panel_minimal_cover
        baseLiveVideoPanel0.mIvToMedium = (ImageView)Utils.castView(view3, 0x7F0A047E, "field \'mIvToMedium\'", ImageView.class);  // id:fpv_panel_minimal_cover
        this.dDy = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(baseLiveVideoPanel0) {
            final BaseLiveVideoPanel_ViewBinding dDA;
            final BaseLiveVideoPanel dDz;

            {
                BaseLiveVideoPanel_ViewBinding.this = baseLiveVideoPanel_ViewBinding0;
                this.dDz = baseLiveVideoPanel0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        baseLiveVideoPanel0.mTvCameraName = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0719, "field \'mTvCameraName\'", TextView.class);  // id:live_video_cameraName
        baseLiveVideoPanel0.mVideoView = (VideoProxyView)Utils.findRequiredViewAsType(view0, 0x7F0A071F, "field \'mVideoView\'", VideoProxyView.class);  // id:live_video_textureView
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        BaseLiveVideoPanel baseLiveVideoPanel0 = this.dDv;
        if(baseLiveVideoPanel0 != null) {
            this.dDv = null;
            baseLiveVideoPanel0.mIvToSelectVideo = null;
            baseLiveVideoPanel0.mIvToMinimize = null;
            baseLiveVideoPanel0.mIvToMedium = null;
            baseLiveVideoPanel0.mTvCameraName = null;
            baseLiveVideoPanel0.mVideoView = null;
            this.dDw.setOnClickListener(null);
            this.dDw = null;
            this.dDx.setOnClickListener(null);
            this.dDx = null;
            this.dDy.setOnClickListener(null);
            this.dDy = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

