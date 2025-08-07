package com.dji.industry.pilot.flightbase.avoidance;

import android.content.Context;
import dji.ui.utils.DJIVisualSoundPlayer;
import io.reactivex.disposables.Disposable;

public abstract class RadarSoundAlert {
    private Disposable csu;
    private DJIVisualSoundPlayer dsI;
    private boolean dsJ;
    private Context mContext;

    private void Kkkkkkkkk(Long long0) throws Exception {
    }

    public void Ss(Context context0) {
    }

    protected abstract int asb();

    public boolean isEnabled() {
        return this.dsJ;
    }

    public static void lambda$7T1DD8225KrGSVHzzO8XNEi3-vo(RadarSoundAlert radarSoundAlert0, Long long0) {
        radarSoundAlert0.Kkkkkkkkk(long0);
    }

    protected void play(int v) {
    }

    public void setEnabled(boolean z) {
        this.dsJ = z;
    }

    public void stop() {
    }
}

