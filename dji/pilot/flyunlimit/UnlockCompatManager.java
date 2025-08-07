package dji.pilot.flyunlimit;

import dji.internal.logics.whitelist.listeners.SendEncryptedListToAircraftEventListener;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallback;
import dji.pilot.flyunlimit.interfaces.FlyfrbCommonCallbacks.CompletionCallbackWith;
import dji.pilot.flyunlimit.util.FUUtils;

public class UnlockCompatManager extends UnlockCompatFcAbstraction {
    static class LazyHolder {
        private static final UnlockCompatManager lzi;

        static {
        }

        static UnlockCompatManager dLG() {
        }
    }

    private UnlockCompatFcAbstraction lzg;
    private UnlockCompatFcAbstraction lzh;

    private UnlockCompatManager() {
    }

    UnlockCompatManager(dji.pilot.flyunlimit.UnlockCompatManager.1 unlockCompatManager$10) {
    }

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, CompletionCallbackWith flyfrbCommonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback flyfrbCommonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SendEncryptedListToAircraftEventListener sendEncryptedListToAircraftEventListener0) {
    }

    private UnlockCompatFcAbstraction dLF() {
        return FUUtils.dLI() ? this.lzg : this.lzh;
    }

    public static UnlockCompatManager getInstance() {
    }

    @Override  // dji.pilot.flyunlimit.UnlockCompatFcAbstraction
    public void onDestroy() {
    }

    class dji.pilot.flyunlimit.UnlockCompatManager.1 {
    }

}

