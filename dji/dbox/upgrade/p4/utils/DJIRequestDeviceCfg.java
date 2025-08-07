package dji.dbox.upgrade.p4.utils;

import android.content.Context;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpCfgModel;
import dji.dbox.upgrade.p4.model.paser.DJIUpXmlPaser;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCommonGetCfgFile;
import dji.midware.interfaces.DJIDataCallBack;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class DJIRequestDeviceCfg {
    public interface DJIRequestCfgListener {
        void GU();

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpCfgModel arg1);
    }

    private String TAG;
    private byte[] buffer;
    private int bufferSize;
    private final Context context;
    private final DeviceType deviceType;
    private final DJIRequestCfgListener iWh;
    private final int iXa;
    private boolean jaP;
    private DJIUpCfgModel jaQ;
    private String jaR;
    private File jaS;
    private FileOutputStream jaT;
    private DataCommonGetCfgFile jaU;
    private int jaV;
    private long jaW;
    private long jaX;
    private long jaY;
    private boolean jaZ;
    private DJIDataCallBack jba;
    private final String productId;
    private int retryTime;

    public DJIRequestDeviceCfg(Context context0, DeviceType deviceType0, int v, DJIUpDeviceType dJIUpDeviceType0, DJIRequestCfgListener dJIRequestDeviceCfg$DJIRequestCfgListener0) {
        this.jaP = false;
        this.TAG = "DJIRequestDeviceCfg";
        this.jaR = "";
        this.jaS = null;
        this.jaT = null;
        this.jaU = new DataCommonGetCfgFile();
        this.buffer = new byte[0x400];
        this.bufferSize = 0;
        this.jaV = -1;
        this.jaW = -1L;
        this.jaX = 0L;
        this.jaY = 0L;
        this.jaZ = false;
        this.retryTime = 0;
        this.jba = new DJIDataCallBack() {
            final DJIRequestDeviceCfg jbb;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        };
        this.context = context0;
        this.deviceType = deviceType0;
        this.iXa = v;
        this.productId = dJIUpDeviceType0.toString();
        this.jaP = DJIUpDeviceType.isSupportCompareOffline(dJIUpDeviceType0);
        this.iWh = dJIRequestDeviceCfg$DJIRequestCfgListener0;
        String s = context0.getFilesDir() + "/upCfgFiles/" + dJIUpDeviceType0;
        File file0 = new File(s);
        if(!file0.exists()) {
            file0.mkdirs();
        }
        this.jaR = s + "/deviceCfg-" + deviceType0 + ".xml";
        this.jaS = new File(this.jaR);
    }

    public void Fy(int v) {
    }

    private static String Wwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
        int v = dJIRequestDeviceCfg0.retryTime;
        dJIRequestDeviceCfg0.retryTime = v + 1;
        return v;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    static DJIRequestCfgListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    static DeviceType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0, int v) {
    }

    static DJIUpCfgModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0, DJIUpCfgModel dJIUpCfgModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRequestDeviceCfg dJIRequestDeviceCfg0) {
    }

    public void cOP() {
        DJIUpConstants.LOGD(this.TAG, this.deviceType + " getCfgCallBack start isToLocal=" + this.jaP);
        if((this.jaP) && !ServiceManager.getInstance().isConnected()) {
            File file0 = new File(DJIRequestDeviceCfg.Wwwwwwwwwwwww(this.context, this.productId, this.deviceType.toString()));
            if(file0.exists()) {
                try {
                    this.jaQ = DJIUpXmlPaser.Illllllllllllllllllll(file0);
                    if(this.jaQ != null) {
                        this.iWh.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jaQ);
                        return;
                    }
                    this.cQR();
                }
                catch(FileNotFoundException fileNotFoundException0) {
                    fileNotFoundException0.printStackTrace();
                    this.cQR();
                }
                return;
            }
            this.cQR();
            return;
        }
        FileOutputStream fileOutputStream0 = this.jaT;
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.close();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                this.jaT = null;
                goto label_28;
            }
            this.jaT = null;
        }
    label_28:
        this.cQS();
    }

    private void cQN() throws IOException {
    }

    private void cQR() {
    }

    private void cQS() {
    }

    private void cQT() {
    }

    public void cancel() {
    }

    private static String cy(Context context0) {
    }

    public void resetStatus() {
    }

    class dji.dbox.upgrade.p4.utils.DJIRequestDeviceCfg.2 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$Ccode;

        static {
        }
    }

}

