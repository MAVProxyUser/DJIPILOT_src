package dji.internal.liveview;

import android.util.SparseArray;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;

public class DJIVideoStreamManagerProvider {
    static class Holder {
        private static final DJIVideoStreamManagerProvider jyZ;

        static {
        }

        static DJIVideoStreamManagerProvider daG() {
        }
    }

    private PlatformType jyW;
    private DJIVideoStreamManager jyX;
    private SparseArray jyY;

    private DJIVideoStreamManagerProvider() {
    }

    DJIVideoStreamManagerProvider(dji.internal.liveview.DJIVideoStreamManagerProvider.1 dJIVideoStreamManagerProvider$10) {
    }

    private DJIVideoStreamManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0) {
    }

    public DJIVideoStreamManager daD() {
    }

    private void daE() {
    }

    private void daF() {
        this.jyW = DJIComponentManager.getInstance().dmC();
        this.jyX = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jyW);
        DJIVideoStreamManager dJIVideoStreamManager0 = this.jyX;
        if(dJIVideoStreamManager0 != null) {
            dJIVideoStreamManager0.onCreate();
        }
    }

    public static DJIVideoStreamManagerProvider getInstance() {
    }

    class dji.internal.liveview.DJIVideoStreamManagerProvider.1 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$PlatformType;

        static {
        }
    }

}

