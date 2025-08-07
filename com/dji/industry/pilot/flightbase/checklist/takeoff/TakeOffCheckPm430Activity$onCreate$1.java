package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pilot.R.id;
import kotlin.jvm.internal.Intrinsics;

final class TakeOffCheckPm430Activity.onCreate.1 implements View.OnClickListener {
    final TakeOffCheckPm430Activity dxr;

    TakeOffCheckPm430Activity.onCreate.1(TakeOffCheckPm430Activity takeOffCheckPm430Activity0) {
        this.dxr = takeOffCheckPm430Activity0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        try {
            PlayerState playerState0 = ((VideoPlayView)this.dxr.nc(id.videoPlayView)).getPlayerState();
            if(Intrinsics.areEqual(playerState0, PAUSED.dxh)) {
                TakeOffCheckPm430Activity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dxr).start();
                return;
            }
            if(Intrinsics.areEqual(playerState0, COMPLETED.dxc)) {
                VideoPlayView videoPlayView0 = (VideoPlayView)this.dxr.nc(id.videoPlayView);
                if(videoPlayView0 != null) {
                    videoPlayView0.replay();
                    return;
                }
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            TakeOffCheckPm430Activity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dxr, this.dxr.dxp);
            return;
        }
    }
}

