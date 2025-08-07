package dji.midware.sdk;

public class InternalDataProtectionGuard {
    static class LazyHolder {
        private static final InternalDataProtectionGuard lhd;

        static {
            LazyHolder.lhd = new InternalDataProtectionGuard(null);
        }
    }

    public static final int NO_ERROR;
    private boolean lgZ;
    private boolean lha;
    private boolean lhb;
    private final boolean lhc;

    private InternalDataProtectionGuard() {
    }

    InternalDataProtectionGuard(dji.midware.sdk.InternalDataProtectionGuard.1 internalDataProtectionGuard$10) {
    }

    public boolean dGi() {
    }

    public boolean dGj() {
    }

    public static InternalDataProtectionGuard getInstance() {
        return LazyHolder.lhd;
    }

    public int va(boolean z) {
    }

    class dji.midware.sdk.InternalDataProtectionGuard.1 {
    }

}

