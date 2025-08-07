package com.dji.industry.pilot.playback;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class PlayBackActivity_ViewBinding implements Unbinder {
    private PlayBackActivity gcm;
    private View gcn;

    public PlayBackActivity_ViewBinding(PlayBackActivity playBackActivity0) {
    }

    public PlayBackActivity_ViewBinding(PlayBackActivity playBackActivity0, View view0) {

        class com.dji.industry.pilot.playback.PlayBackActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final PlayBackActivity gco;
            final PlayBackActivity_ViewBinding gcp;

            com.dji.industry.pilot.playback.PlayBackActivity_ViewBinding.1(PlayBackActivity_ViewBinding playBackActivity_ViewBinding0, PlayBackActivity playBackActivity0) {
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

