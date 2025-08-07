package dji.pilot.flyunlimit;

import dji.common.DJIFlyForbidError;
import dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener;
import dji.pilot.flyunlimit.interfaces.CommonHttpCallback;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallback;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallbackWith;

public abstract class UnlockCompatFcAbstraction {
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, boolean arg2, CompletionCallbackWith arg3);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback flyfrbCommonCallbacks$CompletionCallback0) {

        class dji.pilot.flyunlimit.UnlockCompatFcAbstraction.1 implements CommonHttpCallback {
            final CompletionCallback jBi;
            final UnlockCompatFcAbstraction lzf;

            dji.pilot.flyunlimit.UnlockCompatFcAbstraction.1(UnlockCompatFcAbstraction unlockCompatFcAbstraction0, CompletionCallback flyfrbCommonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.pilot.flyunlimit.interfaces.CommonHttpCallback
            public void onFailure(int v, String s) {
                CompletionCallback flyfrbCommonCallbacks$CompletionCallback0 = this.jBi;
                if(flyfrbCommonCallbacks$CompletionCallback0 != null) {
                    flyfrbCommonCallbacks$CompletionCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlyForbidError.COMMON_EXECUTION_FAILED);
                }
            }

            @Override  // dji.pilot.flyunlimit.interfaces.CommonHttpCallback
            public void onSuccess() {
                CompletionCallback flyfrbCommonCallbacks$CompletionCallback0 = this.jBi;
                if(flyfrbCommonCallbacks$CompletionCallback0 != null) {
                    flyfrbCommonCallbacks$CompletionCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SendEncryptedListToAircraftEventListener sendEncryptedListToAircraftEventListener0) {
    }

    public abstract void onDestroy();
}

