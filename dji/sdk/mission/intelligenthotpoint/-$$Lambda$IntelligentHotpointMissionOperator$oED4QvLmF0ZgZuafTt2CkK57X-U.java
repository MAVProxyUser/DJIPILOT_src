package dji.sdk.mission.intelligenthotpoint;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;

public final class -..Lambda.IntelligentHotpointMissionOperator.oED4QvLmF0ZgZuafTt2CkK57X-U implements CompletionCallback {
    private final CompletionCallback f$0;

    public -..Lambda.IntelligentHotpointMissionOperator.oED4QvLmF0ZgZuafTt2CkK57X-U(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        IntelligentHotpointMissionOperator.lambda$stopMission$7(this.f$0, dJIError0);
    }
}

