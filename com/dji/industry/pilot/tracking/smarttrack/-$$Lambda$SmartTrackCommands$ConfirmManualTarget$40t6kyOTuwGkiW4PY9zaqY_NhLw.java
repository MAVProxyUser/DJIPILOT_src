package com.dji.industry.pilot.tracking.smarttrack;

import dji.sdk.mission.smarttrack.SmartTrackOperator;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;

public final class -..Lambda.SmartTrackCommands.ConfirmManualTarget.40t6kyOTuwGkiW4PY9zaqY_NhLw implements CompletableOnSubscribe {
    private final ConfirmManualTarget f$0;
    private final SmartTrackOperator f$1;

    public -..Lambda.SmartTrackCommands.ConfirmManualTarget.40t6kyOTuwGkiW4PY9zaqY_NhLw(ConfirmManualTarget smartTrackCommands$ConfirmManualTarget0, SmartTrackOperator smartTrackOperator0) {
        this.f$0 = smartTrackCommands$ConfirmManualTarget0;
        this.f$1 = smartTrackOperator0;
    }

    @Override  // io.reactivex.CompletableOnSubscribe
    public final void subscribe(CompletableEmitter completableEmitter0) {
        ConfirmManualTarget.lambda$40t6kyOTuwGkiW4PY9zaqY_NhLw(this.f$0, this.f$1, completableEmitter0);
    }
}

