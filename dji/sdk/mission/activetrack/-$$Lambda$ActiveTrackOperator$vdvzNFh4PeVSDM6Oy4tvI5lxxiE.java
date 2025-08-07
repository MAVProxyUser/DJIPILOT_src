package dji.sdk.mission.activetrack;

import dji.common.error.DJIError;
import dji.common.mission.activetrack.ActiveTrackMission;
import dji.common.util.CommonCallbacks.CompletionCallback;

public final class -..Lambda.ActiveTrackOperator.vdvzNFh4PeVSDM6Oy4tvI5lxxiE implements CompletionCallback {
    private final ActiveTrackOperator f$0;
    private final CompletionCallback f$1;
    private final ActiveTrackMission f$2;

    public -..Lambda.ActiveTrackOperator.vdvzNFh4PeVSDM6Oy4tvI5lxxiE(ActiveTrackOperator activeTrackOperator0, CompletionCallback commonCallbacks$CompletionCallback0, ActiveTrackMission activeTrackMission0) {
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        this.f$0.lambda$startTracking$4$ActiveTrackOperator(this.f$1, this.f$2, dJIError0);
    }
}

