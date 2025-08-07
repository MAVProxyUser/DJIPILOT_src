package com.dji.industry.pilot.flightbase.liveshare.videoinfo;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class LiveVideoInfoWidget_ViewBinding implements Unbinder {
    private LiveVideoInfoWidget dCF;

    public LiveVideoInfoWidget_ViewBinding(LiveVideoInfoWidget liveVideoInfoWidget0) {
        this(liveVideoInfoWidget0, liveVideoInfoWidget0);
    }

    public LiveVideoInfoWidget_ViewBinding(LiveVideoInfoWidget liveVideoInfoWidget0, View view0) {
        this.dCF = liveVideoInfoWidget0;
        liveVideoInfoWidget0.mFrameValueTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0714, "field \'mFrameValueTv\'", TextView.class);  // id:live_status_frame_value
        liveVideoInfoWidget0.mVideoRateValueTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0718, "field \'mVideoRateValueTv\'", TextView.class);  // id:live_status_video_rate_value
        liveVideoInfoWidget0.mAudioRateValueTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0712, "field \'mAudioRateValueTv\'", TextView.class);  // id:live_status_audio_rate_value
        liveVideoInfoWidget0.mCacheListValueTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0713, "field \'mCacheListValueTv\'", TextView.class);  // id:live_status_cache_list_value
        liveVideoInfoWidget0.mNetworkValueTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0717, "field \'mNetworkValueTv\'", TextView.class);  // id:live_status_network_value
        liveVideoInfoWidget0.mBaseLiveLayoutLl = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0715, "field \'mBaseLiveLayoutLl\'", LinearLayout.class);  // id:live_status_info_layout
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        LiveVideoInfoWidget liveVideoInfoWidget0 = this.dCF;
        if(liveVideoInfoWidget0 != null) {
            this.dCF = null;
            liveVideoInfoWidget0.mFrameValueTv = null;
            liveVideoInfoWidget0.mVideoRateValueTv = null;
            liveVideoInfoWidget0.mAudioRateValueTv = null;
            liveVideoInfoWidget0.mCacheListValueTv = null;
            liveVideoInfoWidget0.mNetworkValueTv = null;
            liveVideoInfoWidget0.mBaseLiveLayoutLl = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

