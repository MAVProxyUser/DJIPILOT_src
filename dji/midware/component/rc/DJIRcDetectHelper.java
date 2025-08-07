package dji.midware.component.rc;

import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataCommonGetDeviceInfo;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataRcHandShake;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import java.util.Locale;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIRcDetectHelper {
    static class SingletonHolder {
        private static final DJIRcDetectHelper kcN;

        static {
            SingletonHolder.kcN = new DJIRcDetectHelper(null);
        }

        static DJIRcDetectHelper doM() {
        }
    }

    private static final String TAG;
    private static final String kcD;
    private DataCommonGetVersion kcE;
    private DataCommonGetDeviceInfo kcF;
    private DataCommonGetVersion kcG;
    public static final String kcH;
    private String kcI;
    private RcComponentType kcJ;

    static {
    }

    private DJIRcDetectHelper() {
    }

    DJIRcDetectHelper(dji.midware.component.rc.DJIRcDetectHelper.1 dJIRcDetectHelper$10) {
    }

    private void Www(String s, boolean z) {
    }

    static DataCommonGetVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRcDetectHelper dJIRcDetectHelper0, DataCommonGetVersion dataCommonGetVersion0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCommonGetVersion dataCommonGetVersion0) {
    }

    public static ProductType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCommonGetVersion dataCommonGetVersion0) {
    }

    static DataCommonGetDeviceInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRcDetectHelper dJIRcDetectHelper0) {
    }

    static DataCommonGetDeviceInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRcDetectHelper dJIRcDetectHelper0, DataCommonGetDeviceInfo dataCommonGetDeviceInfo0) {
    }

    static DataCommonGetVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRcDetectHelper dJIRcDetectHelper0, DataCommonGetVersion dataCommonGetVersion0) {
        dJIRcDetectHelper0.kcE = dataCommonGetVersion0;
        return dataCommonGetVersion0;
    }

    static String access$300() {
    }

    static String bHm() {
    }

    public void destroy() {
    }

    public RcComponentType dmE() {
    }

    public DataCommonGetVersion doB() {
    }

    public DataCommonGetVersion doC() {
    }

    public ProductType doD() {
    }

    public ProductType doE() {
    }

    private void doF() {

        class dji.midware.component.rc.DJIRcDetectHelper.1 implements DJIDataCallBack {
            final DataCommonGetVersion kcK;
            final DJIRcDetectHelper kcL;

            dji.midware.component.rc.DJIRcDetectHelper.1(DataCommonGetVersion dataCommonGetVersion0) {
                DJIRcDetectHelper.this = dJIRcDetectHelper0;
                this.kcK = dataCommonGetVersion0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void doG() {

        class dji.midware.component.rc.DJIRcDetectHelper.2 implements DJIDataCallBack {
            final DJIRcDetectHelper kcL;
            final DataCommonGetDeviceInfo kcM;

            dji.midware.component.rc.DJIRcDetectHelper.2(DJIRcDetectHelper dJIRcDetectHelper0, DataCommonGetDeviceInfo dataCommonGetDeviceInfo0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void doH() {
        if(this.kcF != null) {
            this.kcF = null;
            DJIEventBusUtil.getDefault().post(this);
        }
    }

    private void doI() {
        if(this.kcE != null) {
            this.kcE = null;
            DJIEventBusUtil.getDefault().post(this);
        }
    }

    private void doJ() {

        class dji.midware.component.rc.DJIRcDetectHelper.3 implements DJIDataCallBack {
            final DataCommonGetVersion kcK;
            final DJIRcDetectHelper kcL;

            dji.midware.component.rc.DJIRcDetectHelper.3(DJIRcDetectHelper dJIRcDetectHelper0, DataCommonGetVersion dataCommonGetVersion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJIRcDetectHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kcL, this.kcK);
                DJILog.logWriteD("DJIRcDetectHelper", DJIRcDetectHelper.bHm() + " GetKumquat ");
                DJIEventBusUtil.getDefault().post(this.kcL);
            }
        }

    }

    private void doK() {
    }

    public RcHardWareType doL() {
        return this.kcE == null ? null : RcHardWareType.getByOsdData(this.kcE.getRecData());
    }

    private static String getDate() {
    }

    public static final DJIRcDetectHelper getInstance() {
    }

    public void init() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        DJILogHelper.getInstance().LOGD(DJIRcDetectHelper.TAG, "DataEvent = " + dataEvent0, false, false);
        this.kcJ = null;
        if(dataEvent0 == DataEvent.ConnectLose) {
            this.doH();
            this.doI();
            this.doK();
        }
        else {
            this.doG();
            this.doF();
            this.doJ();
        }
        this.Www(String.format(Locale.US, "DataEvent=%s", dataEvent0), true);
    }

    public void onEvent3BackgroundThread(DataRcHandShake dataRcHandShake0) {
    }

    public void xG(String s) {
        this.Www(s, false);
    }
}

