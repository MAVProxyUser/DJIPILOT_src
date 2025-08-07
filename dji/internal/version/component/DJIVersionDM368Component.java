package dji.internal.version.component;

import android.content.Context;
import dji.internal.version.DJIModelUpgradePackList.DJIUpgradePack;
import dji.internal.version.DJIModelUpgradePackList;
import dji.internal.version.DJIVersionBaseComponent;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetCfgFile.DJIUpgradeFileType;
import dji.midware.data.model.P3.DataCommonGetCfgFile;
import dji.midware.interfaces.DJIDataCallBack;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class DJIVersionDM368Component extends DJIVersionBaseComponent {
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
    private int retryTimes;

    public DJIVersionDM368Component() {
        this.jaR = null;
        this.jaT = null;
        this.buffer = new byte[0x400];
        this.bufferSize = 0;
        this.jaW = -1L;
        this.jaX = 0L;
        this.jaY = 0L;
        this.retryTimes = 0;
        this.jaS = null;
        this.jaU = new DataCommonGetCfgFile();
        this.jba = new DJIDataCallBack() {
            final DJIVersionDM368Component jOF;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        };
        this.jOw = "";
        this.jOE = false;
    }

    private void Illlllllllllllllll(File file0) throws FileNotFoundException {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0, long v) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0, long v) {
    }

    static DataCommonGetCfgFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0) {
        return dJIVersionDM368Component0.jaW;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0, long v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVersionDM368Component dJIVersionDM368Component0, File file0) throws FileNotFoundException {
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
        DataCommonGetCfgFile dataCommonGetCfgFile0 = this.jaU.setReceiveType(this.dhr());
        long v = this.jaW;
        long v1 = this.jaY;
        DJIDataCallBack dJIDataCallBack0 = this.jba;
        dataCommonGetCfgFile0.setReceiveId(this.dhs()).setType(DJIUpgradeFileType.CFG).setLength(v).setOffset(v1).start(dJIDataCallBack0);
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

    protected DeviceType dhr() {
    }

    protected int dhs() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public String getComponentName() {
    }

    @Override  // dji.internal.version.DJIVersionBaseComponent
    public void init(Context context0) {
    }
}

