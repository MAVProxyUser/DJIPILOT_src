package dji.internal.version;

import android.content.Context;
import dji.log.DJILog;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus;
import dji.midware.util.DJIEventBusUtil;

public class DJIVersionPlatform {
    private static final String TAG;
    private Context context;
    private static final boolean jNV;
    private DJIVersionBaseComponent jOe;
    private PlatformType jOf;

    public DJIVersionPlatform() {
        this.jOf = PlatformType.None;
        this.jOe = null;
        this.context = null;
    }

    private DJIVersionBaseComponent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0) {
    }

    public void destroy() {
    }

    public String getVersion() {
    }

    public void init(Context context0) {
    }

    public void onEvent3BackgroundThread(DJIVersionBaseComponent dJIVersionBaseComponent0) {
    }

    public void onEvent3BackgroundThread(PlatformType dJIComponentManager$PlatformType0) {
    }

    public void onEvent3BackgroundThread(DataCommonGetPushUpgradeStatus dataCommonGetPushUpgradeStatus0) {
    }

    private void updateValue() {
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        DJILog.d("DJIVersionPlatform", "DJIVersionPlatform updateValue: " + dJIComponentManager$PlatformType0, new Object[0]);
        if(dJIComponentManager$PlatformType0 == PlatformType.None || dJIComponentManager$PlatformType0 == PlatformType.Unknown) {
            dJIComponentManager$PlatformType0 = PlatformType.None;
        }
        if(dJIComponentManager$PlatformType0 == this.jOf) {
            return;
        }
        DJIVersionBaseComponent dJIVersionBaseComponent0 = this.jOe;
        if(dJIVersionBaseComponent0 != null) {
            dJIVersionBaseComponent0.destroy();
            this.jOe = null;
        }
        this.jOf = dJIComponentManager$PlatformType0;
        this.jOe = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOf);
        DJIVersionBaseComponent dJIVersionBaseComponent1 = this.jOe;
        if(dJIVersionBaseComponent1 != null) {
            dJIVersionBaseComponent1.init(this.context);
        }
        if(this.jOe == null) {
            DJIEventBusUtil.getDefault().post(this);
            return;
        }
        DJILog.d("DJIVersionPlatform", "DJIVersionPlatform : " + this.jOe.dhe(), new Object[0]);
    }

    class dji.internal.version.DJIVersionPlatform.1 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$PlatformType;

        static {
        }
    }

}

