package com.dji.industry.pilot.playback;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class RemoteVideoPlayerActivity_ViewBinding implements Unbinder {
    private RemoteVideoPlayerActivity gcU;
    private View gcV;

    public RemoteVideoPlayerActivity_ViewBinding(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    public RemoteVideoPlayerActivity_ViewBinding(RemoteVideoPlayerActivity remoteVideoPlayerActivity0, View view0) {

        class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final RemoteVideoPlayerActivity gcW;
            final RemoteVideoPlayerActivity_ViewBinding gcX;

            com.dji.industry.pilot.playback.RemoteVideoPlayerActivity_ViewBinding.1(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
                RemoteVideoPlayerActivity_ViewBinding.this = remoteVideoPlayerActivity_ViewBinding0;
                this.gcW = remoteVideoPlayerActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gcW.onClickVideoFrame();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

