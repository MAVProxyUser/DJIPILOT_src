package com.dji.industry.pilot.missionflight.common.operator;

import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;

public final class -..Lambda.PilotMissionControlImplV2.bFmCjI7SeUNPwWmamh6y6Bgh1qU implements CompletableOnSubscribe {
    private final PilotMissionControlImplV2 f$0;
    private final WaypointMissionV2Impl f$1;

    public -..Lambda.PilotMissionControlImplV2.bFmCjI7SeUNPwWmamh6y6Bgh1qU(PilotMissionControlImplV2 pilotMissionControlImplV20, WaypointMissionV2Impl waypointMissionV2Impl0) {
        this.f$0 = pilotMissionControlImplV20;
        this.f$1 = waypointMissionV2Impl0;
    }

    @Override  // io.reactivex.CompletableOnSubscribe
    public final void subscribe(CompletableEmitter completableEmitter0) {
        PilotMissionControlImplV2.lambda$bFmCjI7SeUNPwWmamh6y6Bgh1qU(this.f$0, this.f$1, completableEmitter0);
    }
}

