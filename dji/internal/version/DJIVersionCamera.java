package dji.internal.version;

import android.content.Context;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.util.DJIEventBusUtil;

public class DJIVersionCamera {
    private static final String TAG;
    private Context context;
    private static final boolean jNV;
    private CameraComponentType jOd;
    private DJIVersionBaseComponent jOe;

    private void Wwwww(String s, boolean z) {
    }

    private DJIVersionBaseComponent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    public void bPu() {
    }

    public String getVersion() {
        return this.jOe == null ? null : this.jOe.dhe();
    }

    public void init(Context context0) {
        this.context = context0;
        DJIRemoteVersionInfo.getInstance().init(this.context);
        DJIEventBusUtil.register(this);
        this.updateValue();
    }

    private void log(String s) {
    }

    public void onEvent3BackgroundThread(DJIVersionBaseComponent dJIVersionBaseComponent0) {
    }

    public void onEvent3BackgroundThread(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    private void updateValue() {
    }

    class dji.internal.version.DJIVersionCamera.1 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType;

        static {
            dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType = new int[CameraComponentType.values().length];
            try {
                dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[CameraComponentType.X3.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[CameraComponentType.X5.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[CameraComponentType.X5R.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[CameraComponentType.Z3.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[CameraComponentType.TAU336.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[CameraComponentType.TAU640.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionCamera.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[CameraComponentType.XT2.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

