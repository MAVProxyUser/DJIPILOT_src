package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.view.View;

final class VideoPlayView.onCompletion.1 implements Runnable {
    final VideoPlayView dxB;

    VideoPlayView.onCompletion.1(VideoPlayView videoPlayView0) {
        this.dxB = videoPlayView0;
        super();
    }

    @Override
    public final void run() {
        View view0 = this.dxB.getCover();
        if(view0 != null) {
            view0.setVisibility(0);
        }
    }
}

