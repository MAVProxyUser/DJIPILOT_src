package dji.sdk.mission.tapfly;

import dji.internal.mission.abstraction.tapfly.TapFlyAbstractionDataHolder;
import dji.thirdparty.rx.functions.Action1;

public final class -..Lambda.TapFlyMissionOperator.0RvXbHiMYoBvYN0HUWckE22eoYM implements Action1 {
    private final TapFlyMissionOperatorListener f$0;

    public -..Lambda.TapFlyMissionOperator.0RvXbHiMYoBvYN0HUWckE22eoYM(TapFlyMissionOperatorListener tapFlyMissionOperatorListener0) {
        this.f$0 = tapFlyMissionOperatorListener0;
    }

    @Override  // dji.thirdparty.rx.functions.Action1
    public final void call(Object object0) {
        TapFlyMissionOperator.lambda$addListener$2(this.f$0, ((TapFlyAbstractionDataHolder)object0));
    }
}

