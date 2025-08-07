package dji.sdk.mission.activetrack;

import dji.internal.mission.abstraction.activetrack.ActiveTrackAbstractionDataHolder;
import dji.thirdparty.rx.functions.Action1;

public final class -..Lambda.ActiveTrackOperator.0VBE7uY7gCj8ea83irg8By09anM implements Action1 {
    private final ActiveTrackOperator f$0;

    public -..Lambda.ActiveTrackOperator.0VBE7uY7gCj8ea83irg8By09anM(ActiveTrackOperator activeTrackOperator0) {
        this.f$0 = activeTrackOperator0;
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public final void call(Object object0) {
        this.f$0.lambda$startListening$0$ActiveTrackOperator(((ActiveTrackAbstractionDataHolder)object0));
    }
}

