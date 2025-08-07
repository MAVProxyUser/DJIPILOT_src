package dji.dbox.upgrade.p4.statemachine;

import android.text.TextUtils;
import dji.dbox.upgrade.p4.constants.DJIUpConstants;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetDeviceInfo;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.ArrayList;
import java.util.Locale;

public class UpDeviceInfoCollector {
    public interface UpDeviceInfoCollectListener {
        void Wwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class arg1, DJIUpDeviceType arg2, DJIUpDeviceType arg3);

        void cQK();
    }

    private static final String TAG;
    private DeviceType deviceType;
    private ArrayList dnA;
    private DataCommonGetVersion iYw;
    private UpDeviceInfoCollectListener jak;
    private DJIUpP4Event jal;
    private int jam;
    private DataCommonGetVersion jan;
    private DataCommonGetDeviceInfo jao;
    private DataCommonGetVersion jap;
    private int jaq;
    private int jar;

    public UpDeviceInfoCollector() {
        this.iYw = new DataCommonGetVersion();
        this.deviceType = DeviceType.OTHER;
        this.dnA = new ArrayList(1);
        this.jam = 0;
        this.jan = new DataCommonGetVersion();
        this.jao = new DataCommonGetDeviceInfo();
        this.jap = new DataCommonGetVersion();
        this.jaq = 10;
        this.jar = 10;
    }

    static DataCommonGetVersion Wwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static DataCommonGetDeviceInfo Wwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static DataCommonGetVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
        upDeviceInfoCollector0.cQF();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0, int v) {
    }

    static DeviceType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0, int v) {
    }

    static DeviceType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0, DeviceType deviceType0) {
    }

    static DataCommonGetVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0) {
        return upDeviceInfoCollector0.iYw;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollector upDeviceInfoCollector0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpDeviceInfoCollectListener upDeviceInfoCollector$UpDeviceInfoCollectListener0) {
    }

    private void akC() {

        class dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector.2 implements DJIDataCallBack {
            final UpDeviceInfoCollector jas;

            dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector.2(UpDeviceInfoCollector upDeviceInfoCollector0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void cQD() {
    }

    public void cQE() {
    }

    private void cQF() {
        synchronized(this) {
            this.jak.cQK();
            ++this.jam;
            this.iYw.setDeviceType(DeviceType.WHO);
            this.iYw.start(new DJIDataCallBack() {
                final UpDeviceInfoCollector jas;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            }, 500, 2);
        }
    }

    private void cQG() {
        synchronized(this) {
            this.jao.setReceiveType(DeviceType.DM368);
            this.jao.setReceiveId(1);
            this.jao.start(new DJIDataCallBack() {
                final UpDeviceInfoCollector jas;

                {
                    UpDeviceInfoCollector.this = upDeviceInfoCollector0;
                    super();
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    private void cQH() {
        this.jap.setDeviceType(DeviceType.GPS);
        this.jap.setDeviceModel(1);
        this.jap.startForce(new DJIDataCallBack() {
            final UpDeviceInfoCollector jas;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            private void onFinish() {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = UpDeviceInfoCollector.Wwwwwwwwwwwwwwwwwwww(this.jas).getHardwareVer().toLowerCase(Locale.ENGLISH);
                DJIUpConstants.LOGE("UpDeviceInfoCollector", "get bs info " + s);
                if(!TextUtils.isEmpty(s) && (s.contains("pm420")) && !UpDeviceInfoCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jas).contains(DJIUpDeviceType.bs420)) {
                    UpDeviceInfoCollector.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jas).add(DJIUpDeviceType.bs420);
                }
                this.onFinish();
            }
        }, 1000, 3, true);
    }

    private void cQI() {
    }

    private void cQJ() {
    }

    private void done() {
    }

    private void ps(boolean z) {
    }

    public void reset() {
    }

    public void start() {
    }

    class dji.dbox.upgrade.p4.statemachine.UpDeviceInfoCollector.5 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$DeviceType;
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;
        static final int[] gsv;

        static {
        }
    }

}

