package dji.sdk.mission.intelligenthotpoint;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;

public final class -..Lambda.IntelligentHotpointMissionOperator.7k2Qw77QDg4NQj8jgZ946kPBs8M implements CompletionCallback {
    private final CompletionCallback f$0;

    public -..Lambda.IntelligentHotpointMissionOperator.7k2Qw77QDg4NQj8jgZ946kPBs8M(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.f$0 = commonCallbacks$CompletionCallback0;
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        IntelligentHotpointMissionOperator.lambda$resumeMission$6(this.f$0, dJIError0);
    }
}

