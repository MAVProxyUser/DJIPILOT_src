package com.dji.active.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.controller.detector.DeviceDetector.DeviceListener;
import com.dji.active.controller.detector.DeviceDetector;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.ui.ActivateDataManager.ActivateProductType;
import com.dji.active.ui.ActivateDataManager;
import com.dji.active.wm100.IHandleCaptureResult;
import com.dji.active.wm100.controller.WM100SnManager;
import dji.internal.DJIComponentIndexMapper.ComponentType;
import dji.internal.DJIComponentIndexMapper;
import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataBatteryActiveStatus;
import dji.midware.data.model.P3.DataCameraActiveStatus;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataEagleActiveStatus;
import dji.midware.data.model.P3.DataFlycActiveStatus;
import dji.midware.data.model.P3.DataGimbalActiveStatus;
import dji.midware.data.model.P3.DataGlassActiveStatus;
import dji.midware.data.model.P3.DataGpsActiveStatus;
import dji.midware.data.model.P3.DataOsdActiveStatus;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.TYPE;
import dji.midware.interfaces.DJIDataCallBack;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import dji.sdksharedlib.extension.CacheHelper;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIActiveLauncher {
    static class ActivateHandler extends Handler {
        private WeakReference reference;

        public ActivateHandler(DJIActiveLauncher dJIActiveLauncher0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            DJIActiveLauncher dJIActiveLauncher0 = (DJIActiveLauncher)this.reference.get();
            if(dJIActiveLauncher0 == null) {
                return;
            }
            switch(message0.what) {
                case 0: {
                    DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0, true);
                    DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0);
                    return;
                }
                case 1: {
                    DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0, true);
                    DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0);
                    return;
                }
                case 2: {
                    dJIActiveLauncher0.log("reset camera active record.");
                    for(Object object0: dJIActiveLauncher0.bHa.keySet()) {
                        DJISnModel dJIActiveSnModel$DJISnModel0 = (DJISnModel)dJIActiveLauncher0.bHa.get(((String)object0));
                        if(dJIActiveSnModel$DJISnModel0 == null || dJIActiveSnModel$DJISnModel0.deviceType != DeviceType.CAMERA.value()) {
                            continue;
                        }
                        int v = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveSnModel$DJISnModel0.deviceIndex, ComponentType.CAMERA);
                        Boolean boolean0 = (Boolean)CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "Connection");
                        dJIActiveLauncher0.log("camera connect " + boolean0 + " senderid=" + dJIActiveSnModel$DJISnModel0.deviceIndex + " componentIndex=" + v);
                        if(boolean0 != null && !Boolean.FALSE.equals(boolean0)) {
                            continue;
                        }
                        dJIActiveLauncher0.log("camera connect lost senderid=" + dJIActiveSnModel$DJISnModel0.deviceIndex);
                        DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0, false);
                    }
                    if(DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0)) {
                        DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0);
                        return;
                    }
                    return;
                }
                case 3: {
                    DJIActiveLauncher.Wwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveLauncher0);
                    return;
                }
                default: {
                    return;
                }
            }
        }
    }

    static class LazyHolder {
        private static DJIActiveLauncher bHK;

        static {
            LazyHolder.bHK = new DJIActiveLauncher(null);
        }

        static DJIActiveLauncher Hs() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NeedActiveState extends Enum {
        public static final enum NeedActiveState Need;
        public static final enum NeedActiveState NotNeed;
        private static final NeedActiveState[] bHL;

        static {
            NeedActiveState.Need = new NeedActiveState("Need", 0);
            NeedActiveState.NotNeed = new NeedActiveState("NotNeed", 1);
            NeedActiveState.bHL = new NeedActiveState[]{NeedActiveState.Need, NeedActiveState.NotNeed};
        }

        private NeedActiveState(String s, int v) {
        }

        public static NeedActiveState valueOf(String s) {
        }

        public static NeedActiveState[] values() {
        }
    }

    private String TAG;
    private IActiveInject activeInject;
    private static final int bHA;
    private static final int bHB;
    private ActiveOfflineManager bHC;
    private boolean bHD;
    private WM100SnManager bHE;
    private DeviceDetector bHF;
    private DeviceListener bHG;
    private HashMap bHa;
    private static boolean bHh;
    private boolean bHi;
    private boolean bHj;
    private boolean bHk;
    private boolean bHl;
    private boolean bHm;
    private boolean bHn;
    private boolean bHo;
    private int bHp;
    private int bHq;
    private boolean bHr;
    private String bHs;
    private int bHt;
    private int bHu;
    private int bHv;
    private int bHw;
    private boolean bHx;
    private static final int bHy;
    private static final int bHz;
    private Context ctx;
    private Handler handler;
    private static boolean initialized;

    private DJIActiveLauncher() {
    }

    DJIActiveLauncher(com.dji.active.controller.DJIActiveLauncher.1 dJIActiveLauncher$10) {
    }

    public boolean GT() {
    }

    public HashMap GY() {
    }

    private boolean GZ() {
    }

    private boolean Gz() {
    }

    private boolean Ha() {
    }

    private boolean Hb() {
    }

    private boolean Hc() {
        ActivateUtils.log(("active isCanActive isConnectRC:" + this.activeInject.Gy() + ",isRemoteSeted:" + DJIProductManager.getInstance().dpq()));
        return (this.activeInject.Gy()) && (DJIProductManager.getInstance().dpq());
    }

    private void Hd() {
    }

    private void He() {
        synchronized(this) {
            if(!this.handler.hasMessages(1)) {
                this.handler.sendEmptyMessageDelayed(1, ((long)this.bHu));
            }
        }
    }

    private void Hf() {
        synchronized(this) {
            if(!this.handler.hasMessages(3)) {
                this.handler.sendEmptyMessageDelayed(3, ((long)this.bHv));
            }
        }
    }

    private void Hg() {
    }

    private void Hh() {
    }

    private void Hi() {
    }

    private void Hj() {
    }

    private void Hk() {

        class com.dji.active.controller.DJIActiveLauncher.5 implements DJIDataCallBack {
            final DJIActiveLauncher bHH;
            final DataFlycActiveStatus bHI;

            com.dji.active.controller.DJIActiveLauncher.5(DJIActiveLauncher dJIActiveLauncher0, DataFlycActiveStatus dataFlycActiveStatus0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Hl() {
    }

    public String Hm() {
    }

    public boolean Hn() {
    }

    public void Ho() {
    }

    public IHandleCaptureResult Hp() {
    }

    public WM100SnManager Hq() {
    }

    public void Hr() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0) {
        dJIActiveLauncher0.Hi();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0, DJISnModel dJIActiveSnModel$DJISnModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v, String s, byte[] arr_b, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, ProductType productType0, int v, String s, byte[] arr_b) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, String s, byte[] arr_b) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraActiveStatus dataCameraActiveStatus0) {
        TYPE dataAbstractGetPushActiveStatus$TYPE0 = dataCameraActiveStatus0.getType();
        ActivateUtils.log(("silence ActiveCameraGD610,cmdType:" + dataAbstractGetPushActiveStatus$TYPE0.name() + " senderID:" + dataCameraActiveStatus0.getSenderId()));
        if(dataAbstractGetPushActiveStatus$TYPE0 == TYPE.EagleModuleNum) {
            Calendar calendar0 = Calendar.getInstance();
            int v = calendar0.get(1);
            int v1 = calendar0.get(2);
            int v2 = calendar0.get(5);
            int v3 = calendar0.get(11);
            int v4 = calendar0.get(12);
            int v5 = calendar0.get(13);
            new DataCameraActiveStatus().setReceiverId(dataCameraActiveStatus0.getSenderId()).setNonce(dataCameraActiveStatus0.getNonce()).setType(TYPE.EagleUserInfo).setYear(v).setMonth(v1).setDay(v2).setHour(v3).setMin(v4).setSecond(v5).start(new DJIDataCallBack() {
                final DJIActiveLauncher bHH;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        if(dataAbstractGetPushActiveStatus$TYPE0 == TYPE.EaglePush) {
            this.Hg();
            if(DataCameraGetPushStateInfo.getInstance().getCameraType() == CameraType.DJICameraTypeGD610DualLight && !this.bHi) {
                ActivateUtils.log("silence ActiveCameraGD610: GD610_DUAL");
                this.bHi = true;
                int v6 = dataCameraActiveStatus0.getSenderId();
                String s = dataCameraActiveStatus0.getPushSN();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.CAMERA, ProductType.GD610_DUAL, v6, s, dataCameraActiveStatus0.getActivePushData());
                this.Hd();
                return;
            }
            if(DataCameraGetPushStateInfo.getInstance().getCameraType() == CameraType.DJICameraTypeGD610TripleLight && !this.bHi) {
                ActivateUtils.log("silence ActiveCameraGD610: GD610_TRIPLE");
                this.bHi = true;
                int v7 = dataCameraActiveStatus0.getSenderId();
                String s1 = dataCameraActiveStatus0.getPushSN();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.CAMERA, ProductType.GD610_TRIPLE, v7, s1, dataCameraActiveStatus0.getActivePushData());
                this.Hd();
            }
        }
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0) {
        return dJIActiveLauncher0.Gz();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveLauncher dJIActiveLauncher0, boolean z) {
    }

    static boolean access$100() {
    }

    public boolean eB(int v) {
        if(this.bHa != null && this.bHa.size() >= 1) {
            for(Object object0: this.bHa.entrySet()) {
                if(((DJISnModel)((Map.Entry)object0).getValue()).activeType != v) {
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    public boolean eC(int v) {
    }

    public static DJIActiveLauncher getInstance() {
    }

    public void init(Context context0) {

        class com.dji.active.controller.DJIActiveLauncher.2 implements DeviceListener {
            final DJIActiveLauncher bHH;

            com.dji.active.controller.DJIActiveLauncher.2() {
                DJIActiveLauncher.this = dJIActiveLauncher0;
                super();
            }

            @Override  // com.dji.active.controller.detector.DeviceDetector$DeviceListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {
            }

            @Override  // com.dji.active.controller.detector.DeviceDetector$DeviceListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {
            }
        }

    }

    public void log(String s) {
    }

    public void onDestroy() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        ActivateUtils.log(("DataCameraEvent=" + dataCameraEvent0));
        switch(com.dji.active.controller.DJIActiveLauncher.6.$SwitchMap$dji$midware$data$manager$P3$DataCameraEvent[dataCameraEvent0.ordinal()]) {
            case 1: {
                DJILogHelper.getInstance().LOGD(this.TAG, "connect", true, true);
                this.Hk();
                return;
            }
            case 2: {
                break;
            }
            default: {
                return;
            }
        }
        if(ActivateDataManager.getInstance().Iv() == ActivateProductType.SDR) {
            this.Hl();
            return;
        }
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataBatteryActiveStatus dataBatteryActiveStatus0) {
        if((this.Gz()) && !this.GZ() && !TextUtils.isEmpty(dataBatteryActiveStatus0.getPushSN())) {
            String s = dataBatteryActiveStatus0.getPushSN();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.BATTERY, dataBatteryActiveStatus0.getSenderIndex(), s, null, 1);
            if(!this.bHk && (this.Hb())) {
                this.bHk = true;
                ActivateUtils.log("add battery to devices list.");
                this.Hd();
            }
        }
    }

    public void onEvent3BackgroundThread(DataCameraActiveStatus dataCameraActiveStatus0) {
    }

    public void onEvent3BackgroundThread(DataGimbalActiveStatus dataGimbalActiveStatus0) {
    }

    public void onEvent3BackgroundThread(DataGlassActiveStatus dataGlassActiveStatus0) {
    }

    public void onEvent3BackgroundThread(DataGpsActiveStatus dataGpsActiveStatus0) {
    }

    public void onEvent3BackgroundThread(DataOsdActiveStatus dataOsdActiveStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent3MainThread(DataEagleActiveStatus dataEagleActiveStatus0) {
        if(!this.Gz()) {
            return;
        }
        TYPE dataAbstractGetPushActiveStatus$TYPE0 = dataEagleActiveStatus0.getType();
        ActivateUtils.log(("DataEagleActiveStatus: cmdType" + dataAbstractGetPushActiveStatus$TYPE0.name()));
        if(dataAbstractGetPushActiveStatus$TYPE0 == TYPE.EagleModuleNum) {
            ActivateDataManager.getInstance().s(true);
            this.bHq = dataEagleActiveStatus0.dtg();
            DataEagleActiveStatus dataEagleActiveStatus1 = new DataEagleActiveStatus();
            dataEagleActiveStatus1.setType(TYPE.EagleUserInfo);
            dataEagleActiveStatus1.QQOOO(dataEagleActiveStatus0.getNonce());
            dataEagleActiveStatus1.start(new DJIDataCallBack() {
                final DJIActiveLauncher bHH;

                {
                    DJIActiveLauncher.this = dJIActiveLauncher0;
                    super();
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        if(dataAbstractGetPushActiveStatus$TYPE0 == TYPE.EaglePush) {
            HashMap hashMap0 = DataEagleActiveStatus.kqJ;
            if(hashMap0.size() >= this.bHq && this.bHq > 0) {
                Iterator iterator0 = hashMap0.keySet().iterator();
                while(true) {
                label_16:
                    String s = "is null";
                    if(!iterator0.hasNext()) {
                        break;
                    }
                    Object object0 = iterator0.next();
                    String s1 = (String)object0;
                    if(hashMap0.get(s1) == null) {
                        goto label_16;
                    }
                    DeviceType deviceType0 = (DeviceType)((Pair)hashMap0.get(s1)).first;
                    StringBuilder stringBuilder0 = new StringBuilder();
                    stringBuilder0.append("isEagleMainModule1=");
                    stringBuilder0.append(this.eC(deviceType0.value()));
                    stringBuilder0.append(",deviceType:");
                    if(deviceType0 != null) {
                        s = deviceType0.name();
                    }
                    stringBuilder0.append(s);
                    stringBuilder0.append(" sn=");
                    stringBuilder0.append(s1);
                    ActivateUtils.log(stringBuilder0.toString());
                    if(!this.eC(deviceType0.value())) {
                        goto label_16;
                    }
                    this.bHs = s1;
                    ActivateUtils.log(("curSn=" + this.bHs));
                }
                if(!this.bHr) {
                    return;
                }
                this.bHr = false;
                ActivateUtils.log(("get eagle num ok num=" + this.bHq));
                for(Object object1: hashMap0.keySet()) {
                    String s2 = (String)object1;
                    Pair pair0 = (Pair)hashMap0.get(s2);
                    DeviceType deviceType1 = (DeviceType)pair0.first;
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(deviceType1, s2, ((byte[])pair0.second));
                    ActivateUtils.log(("isEagleMainModule2=" + this.eC(deviceType1.value()) + ",deviceType:" + (deviceType1 == null ? "is null" : deviceType1.name()) + " sn=" + s2));
                    if(!this.eC(deviceType1.value())) {
                        continue;
                    }
                    this.bHs = s2;
                    DJIActiveLauncher.bHh = true;
                }
                if(DJIActiveLauncher.bHh) {
                    ActivateUtils.log("start inner active form eagle");
                    this.Hh();
                    return;
                }
                this.Hd();
            }
        }
    }

    public void onEvent3MainThread(DataFlycActiveStatus dataFlycActiveStatus0) {
    }

    public void onEvent3MainThread(FlycSnGetted dJIPublicObject$FlycSnGetted0) {
    }

    class com.dji.active.controller.DJIActiveLauncher.6 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DataCameraEvent;
        static final int[] bHJ;

        static {
        }
    }


    class com.dji.active.controller.DJIActiveLauncher.1 implements DeviceListener {
        final DJIActiveLauncher bHH;

        com.dji.active.controller.DJIActiveLauncher.1() {
            DJIActiveLauncher.this = dJIActiveLauncher0;
            super();
        }

        @Override  // com.dji.active.controller.detector.DeviceDetector$DeviceListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {
        }

        @Override  // com.dji.active.controller.detector.DeviceDetector$DeviceListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {
        }
    }

}

