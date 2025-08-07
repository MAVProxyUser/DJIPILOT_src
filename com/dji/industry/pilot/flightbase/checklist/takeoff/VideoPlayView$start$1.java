package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.view.View;

final class VideoPlayView.start.1 implements Runnable {
    final VideoPlayView dxB;

    VideoPlayView.start.1(VideoPlayView videoPlayView0) {
    }

    @Override
    public final void run() {
        View view0 = this.dxB.getCover();
        if(view0 != null) {
            view0.setVisibility(8);
        }
    }
}

