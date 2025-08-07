package dji.internal.version.component;

import android.content.Context;
import com.dji.frame.util.V_DiskUtil;
import dji.common.error.DJIError;
import dji.internal.version.DJIModelUpgradePackList.DJIUpgradePack;
import dji.internal.version.DJIModelUpgradePackList;
import dji.internal.version.DJIVersionBaseComponent;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetCfgFile;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.ContextUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class DJIVersionRtkBsComponent extends DJIVersionBaseComponent {
    private static final String TAG;
    private byte[] buffer;
    private int bufferSize;
    private boolean jOE;
    private String jOw;
    private String jaR;
    private File jaS;
    private FileOutputStream jaT;
    private DataCommonGetCfgFile jaU;
    private long jaW;
    private long jaX;
    private long jaY;
    private DJIDataCallBack jba;

    static {
    }

    private void Illlllllllllllllll(File file0) throws FileNotFoundException {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
        return dJIVersionRtkBsComponent0.jOw;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
        dJIVersionRtkBsComponent0.cQS();
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
        return dJIVersionRtkBsComponent0.jaX;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
        return dJIVersionRtkBsComponent0.jaY;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0, long v) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
        return dJIVersionRtkBsComponent0.buffer;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0, long v) {
    }

    static DataCommonGetCfgFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0, long v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0, File file0) throws FileNotFoundException {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpgradePack dJIModelUpgradePackList$DJIUpgradePack0) {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIModelUpgradePackList dJIModelUpgradePackList0) {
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
        this.jaS = new File(V_DiskUtil.IIl(ContextUtil.getContext()) + "/DJI/" + "com.dji.industry.pilot" + "/deviceCfg_bs.xml");
        this.jaR = V_DiskUtil.IIl(ContextUtil.getContext()) + "/DJI/" + "com.dji.industry.pilot" + "/deviceCfg_bs.xml";
        DJILog.d("DJIVersionRtkBsComponent", this.jaR, new Object[0]);
        this.cQS();
    }

    class dji.internal.version.component.DJIVersionRtkBsComponent.1 implements DJIDataCallBack {
        final DJIVersionRtkBsComponent jOI;

        dji.internal.version.component.DJIVersionRtkBsComponent.1(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
            DJILog.d(DJIVersionRtkBsComponent.TAG, "Fail" + DJIError.getDJIError(ccode0).getDescription(), new Object[0]);
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

}

