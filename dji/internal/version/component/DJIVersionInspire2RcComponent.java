package dji.internal.version.component;

import android.content.Context;
import dji.internal.version.DJIModelUpgradePackList.DJIUpgradePack;
import dji.internal.version.DJIModelUpgradePackList;
import dji.internal.version.DJIVersionBaseComponent;
import dji.internal.version.VersionController;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetCfgFile;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.natives.UpgradeVerify;
import dji.midware.util.DJIEventBusUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class DJIVersionInspire2RcComponent extends DJIVersionBaseComponent {
    private static final String TAG;
    byte[] buffer;
    int bufferSize;
    private boolean jOE;
    public static final int jOG;
    private String jOw;
    private String jaR;
    File jaS;
    private FileOutputStream jaT;
    DataCommonGetCfgFile jaU;
    long jaW;
    long jaX;
    long jaY;
    private DJIDataCallBack jba;
    private int retryTimes;

    private void Illlllllllllllllll(File file0) throws FileNotFoundException {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0) {
        return dJIVersionInspire2RcComponent0.retryTimes;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0, File file0) throws FileNotFoundException {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradePack dJIModelUpgradePackList$DJIUpgradePack0) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIModelUpgradePackList dJIModelUpgradePackList0) {
        return null;
    }

    protected void cQN() throws IOException {
    }

    private void cQS() {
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
    public String getComponentName() {
    }

    protected int getDeviceId() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public DeviceType getDeviceType() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public void init(Context context0) {
    }

    class dji.internal.version.component.DJIVersionInspire2RcComponent.1 implements DJIDataCallBack {
        final DJIVersionInspire2RcComponent jOH;

        dji.internal.version.component.DJIVersionInspire2RcComponent.1(DJIVersionInspire2RcComponent dJIVersionInspire2RcComponent0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
            DJIVersionInspire2RcComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOH, 0);
            if(this.jOH.jaW == -1L) {
                this.jOH.jaW = this.jOH.jaU.getRelLength();
            }
            this.jOH.bufferSize = this.jOH.jaU.getBuffer(this.jOH.buffer);
            this.jOH.jaY += (long)this.jOH.bufferSize;
            this.jOH.jaX = this.jOH.jaU.getRemainLength();
            try {
                this.jOH.cQN();
            }
            catch(IOException iOException0) {
                DJILog.e("DJIVersionInspire2RcComponent", DJILog.exceptionToString(iOException0), new Object[0]);
                return;
            }
            if(this.jOH.jaX > 0L) {
                DJIVersionInspire2RcComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOH);
                return;
            }
            if(this.jOH.jaX == 0L) {
                String s = DJIVersionInspire2RcComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOH).replace("deviceCfg_rc", "deviceCfg_rc_verify");
                boolean z = UpgradeVerify.native_verifyCfg(DJIVersionInspire2RcComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOH), s, DJIVersionInspire2RcComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOH));
                if(z) {
                    try {
                        File file0 = new File(s);
                        DJIVersionInspire2RcComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOH, file0);
                        VersionController.l("DJIVersionInspire2RcComponent", "Get Device Cfg Success" + DJIVersionInspire2RcComponent.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jOH));
                        DJIEventBusUtil.getDefault().post(this.jOH);
                    }
                    catch(FileNotFoundException fileNotFoundException0) {
                        VersionController.l("DJIVersionInspire2RcComponent", DJILog.exceptionToString(fileNotFoundException0));
                    }
                    return;
                }
                VersionController.l("DJIVersionInspire2RcComponent", "getCfgCallBack native_verifyCfg=" + z);
            }
        }
    }

}

