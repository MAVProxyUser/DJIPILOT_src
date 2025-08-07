package dji.internal.version.component;

import android.content.Context;
import android.os.Handler;
import dji.common.error.DJIError;
import dji.internal.version.DJIModelUpgradePackList.DJIUpgradePack;
import dji.internal.version.DJIModelUpgradePackList;
import dji.internal.version.DJIVersionBaseComponent;
import dji.internal.version.VersionController;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetCfgFile;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.util.DJISDKCacheThreadManager;
import java.util.ArrayList;

public class DJIVersionCmdComponent extends DJIVersionBaseComponent {
    private static final String TAG;
    private static final int jOA;
    private static final int jOB;
    private DJIDataCallBack jOC;
    private String jOw;
    private DataCommonGetCfgFile jOx;
    private static final long jOy;
    private static final long jOz;
    private static final String separator;

    public DJIVersionCmdComponent() {
        this.jOw = "";
        this.jOx = new DataCommonGetCfgFile();
        this.jOC = new DJIDataCallBack() {
            final DJIVersionCmdComponent jOD;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIVersionCmdComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOD).postDelayed(DJIVersionCmdComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOD), 2000L);
                VersionController.l("DJIVersionCmdComponent", "Get package version failed by firmware!" + DJIError.getDJIError(ccode0).getDescription() + " receiver=" + this.jOD.dhr() + " id=" + this.jOD.dhs());
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        };
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionCmdComponent dJIVersionCmdComponent0) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionCmdComponent dJIVersionCmdComponent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionCmdComponent dJIVersionCmdComponent0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionCmdComponent dJIVersionCmdComponent0) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionCmdComponent dJIVersionCmdComponent0) {
    }

    static DataCommonGetCfgFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionCmdComponent dJIVersionCmdComponent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionCmdComponent dJIVersionCmdComponent0, String s) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradePack dJIModelUpgradePackList$DJIUpgradePack0) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIModelUpgradePackList dJIModelUpgradePackList0) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public void destroy() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String[] dhd() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String dhe() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public void dhj() {
    }

    protected DeviceType dhr() {
    }

    protected int dhs() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String getComponentName() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public void init(Context context0) {
        this.handler = new Handler(DJISDKCacheThreadManager.dXD());
        this.jNZ = new -..Lambda.e-j3haz-DMGT2lqydXsODsT7JW8(this);
        this.dhj();
    }
}

