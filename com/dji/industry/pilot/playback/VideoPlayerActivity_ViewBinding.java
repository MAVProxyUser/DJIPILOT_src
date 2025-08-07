package com.dji.industry.pilot.playback;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class VideoPlayerActivity_ViewBinding implements Unbinder {
    private VideoPlayerActivity gdu;
    private View gdv;

    public VideoPlayerActivity_ViewBinding(VideoPlayerActivity videoPlayerActivity0) {
        this(videoPlayerActivity0, videoPlayerActivity0.getWindow().getDecorView());
    }

    public VideoPlayerActivity_ViewBinding(VideoPlayerActivity videoPlayerActivity0, View view0) {

        class com.dji.industry.pilot.playback.VideoPlayerActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final VideoPlayerActivity gdw;
            final VideoPlayerActivity_ViewBinding gdx;

            com.dji.industry.pilot.playback.VideoPlayerActivity_ViewBinding.1(VideoPlayerActivity_ViewBinding videoPlayerActivity_ViewBinding0, VideoPlayerActivity videoPlayerActivity0) {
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

