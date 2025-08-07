package dji.sdk.mission.activetrack;

import dji.common.error.DJIError;
import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.util.CommonCallbacks.CompletionCallback;

public final class -..Lambda.ActiveTrackOperator.6eqTWT7CqGHwJBTrgQv_T9FwFAM implements CompletionCallback {
    private final ActiveTrackOperator f$0;
    private final ActiveTrackMode f$1;
    private final CompletionCallback f$2;

    public -..Lambda.ActiveTrackOperator.6eqTWT7CqGHwJBTrgQv_T9FwFAM(ActiveTrackOperator activeTrackOperator0, ActiveTrackMode activeTrackMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        this.f$0.lambda$switchMode$5$ActiveTrackOperator(this.f$1, this.f$2, dJIError0);
    }
}

