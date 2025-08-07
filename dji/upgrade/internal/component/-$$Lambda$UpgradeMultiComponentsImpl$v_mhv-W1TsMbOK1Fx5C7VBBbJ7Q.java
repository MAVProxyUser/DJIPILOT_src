package dji.upgrade.internal.component;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;

public final class -..Lambda.UpgradeMultiComponentsImpl.v_mhv-W1TsMbOK1Fx5C7VBBbJ7Q implements CompletionCallback {
    private final UpgradeMultiComponentsImpl f$0;
    private final CompletionCallback f$1;
    private final int f$2;

    public -..Lambda.UpgradeMultiComponentsImpl.v_mhv-W1TsMbOK1Fx5C7VBBbJ7Q(UpgradeMultiComponentsImpl upgradeMultiComponentsImpl0, CompletionCallback commonCallbacks$CompletionCallback0, int v) {
        this.f$0 = upgradeMultiComponentsImpl0;
        this.f$1 = commonCallbacks$CompletionCallback0;
        this.f$2 = v;
    }

    @Override  // dji.common.util.CommonCallbacks$CompletionCallback
    public final void onResult(DJIError dJIError0) {
        UpgradeMultiComponentsImpl.lambda$v_mhv-W1TsMbOK1Fx5C7VBBbJ7Q(this.f$0, this.f$1, this.f$2, dJIError0);
    }
}

