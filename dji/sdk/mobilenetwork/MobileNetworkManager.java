package dji.sdk.mobilenetwork;

import dji.common.airlink.PhysicalSource;
import dji.common.error.DJIError;
import dji.common.mobilenetwork.MobileNetworkState.Callback;
import dji.common.mobilenetwork.MobileNetworkState;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.logics.CommonUtil;
import dji.log.DJILog;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataModule4GCardType;
import dji.midware.data.model.P3.DataModule4GGetPushOperator;
import dji.midware.data.model.P3.DataModule4GGetPushSignal;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MobileNetworkManager {
    static class LazyHolder {
        private static final MobileNetworkManager lJf;

        static {
        }

        static MobileNetworkManager dPz() {
        }
    }

    private static final String TAG;
    private boolean isSupported;
    private static final int lIP;
    private static final int lIQ;
    private MobileNetworkState lIR;
    private MobileNetworkState lIS;
    private MobileNetworkState lIT;
    private MobileNetworkLink lIU;
    private MobileNetworkLink lIV;
    private PhysicalSource lIW;
    private Callback lIX;
    private Callback lIY;
    private Callback lIZ;
    private dji.common.airlink.PhysicalSource.Callback lJa;
    private boolean lJb;
    private DJIParamAccessListener lJc;
    private DJIParamAccessListener lJd;

    private MobileNetworkManager() {
    }

    MobileNetworkManager(dji.sdk.mobilenetwork.MobileNetworkManager.1 mobileNetworkManager$10) {
    }

    private boolean Kkkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mobilenetwork.MobileNetworkManager.4 implements DJIActionCallback {
            final MobileNetworkManager lJe;
            final CompletionCallback val$callback;

            dji.sdk.mobilenetwork.MobileNetworkManager.4(MobileNetworkManager mobileNetworkManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBase dataBase0) {
        switch(dji.sdk.mobilenetwork.MobileNetworkManager.6.$SwitchMap$dji$midware$data$config$P3$DeviceType[DeviceType.find(dataBase0.getPack().senderType).ordinal()]) {
            case 1: {
                if((dataBase0 instanceof DataModule4GGetPushSignal)) {
                    this.lIR.updateNetworkSignalInformation(((DataModule4GGetPushSignal)dataBase0));
                }
                if((dataBase0 instanceof DataModule4GGetPushOperator)) {
                    this.lIR.updateNetworkOperatorInformation(((DataModule4GGetPushOperator)dataBase0));
                }
                Callback mobileNetworkState$Callback0 = this.lIX;
                if(mobileNetworkState$Callback0 != null) {
                    mobileNetworkState$Callback0.onUpdate(this.lIR);
                    return;
                }
                return;
            }
            case 2: {
                if((dataBase0 instanceof DataModule4GGetPushSignal)) {
                    this.lIS.updateNetworkSignalInformation(((DataModule4GGetPushSignal)dataBase0));
                }
                if((dataBase0 instanceof DataModule4GGetPushOperator)) {
                    this.lIS.updateNetworkOperatorInformation(((DataModule4GGetPushOperator)dataBase0));
                }
                Callback mobileNetworkState$Callback1 = this.lIY;
                if(mobileNetworkState$Callback1 != null) {
                    mobileNetworkState$Callback1.onUpdate(this.lIS);
                    return;
                }
                return;
            }
            case 3: {
                if((dataBase0 instanceof DataModule4GGetPushSignal)) {
                    this.lIT.updateNetworkSignalInformation(((DataModule4GGetPushSignal)dataBase0));
                }
                if((dataBase0 instanceof DataModule4GGetPushOperator)) {
                    this.lIT.updateNetworkOperatorInformation(((DataModule4GGetPushOperator)dataBase0));
                }
                Callback mobileNetworkState$Callback2 = this.lIZ;
                if(mobileNetworkState$Callback2 != null) {
                    mobileNetworkState$Callback2.onUpdate(this.lIT);
                    return;
                }
                return;
            }
            default: {
                return;
            }
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mobileNetworkState$Callback0) {
    }

    static PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkManager mobileNetworkManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mobileNetworkState$Callback0) {
        this.lIY = mobileNetworkState$Callback0;
    }

    static dji.common.airlink.PhysicalSource.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkManager mobileNetworkManager0) {
    }

    static PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkManager mobileNetworkManager0, PhysicalSource physicalSource0) {
        mobileNetworkManager0.lIW = physicalSource0;
        return physicalSource0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.airlink.PhysicalSource.Callback physicalSource$Callback0) {
        this.lJa = physicalSource$Callback0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mobilenetwork.MobileNetworkManager.3 implements DJISetCallback {
            final MobileNetworkManager lJe;
            final CompletionCallback val$callback;

            dji.sdk.mobilenetwork.MobileNetworkManager.3(MobileNetworkManager mobileNetworkManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mobileNetworkState$Callback0) {
        this.lIX = mobileNetworkState$Callback0;
    }

    public MobileNetworkState dPp() {
    }

    public MobileNetworkState dPq() {
        return this.lIS;
    }

    public MobileNetworkState dPr() {
    }

    public MobileNetworkLink dPs() {
    }

    public MobileNetworkLink dPt() {
    }

    public PhysicalSource dPu() {
    }

    private void dPv() {

        class dji.sdk.mobilenetwork.MobileNetworkManager.5 implements DJIGetCallback {
            final MobileNetworkManager lJe;

            dji.sdk.mobilenetwork.MobileNetworkManager.5(MobileNetworkManager mobileNetworkManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    private void dPw() {
    }

    private void dPx() {
    }

    private void dPy() {
    }

    public void destroy() {
    }

    public static MobileNetworkManager getInstance() {
    }

    private void init() {
        this.lIR = new MobileNetworkState();
        this.lIS = new MobileNetworkState();
        this.lIT = new MobileNetworkState();
        this.lIU = new MobileNetworkLink(0);
        this.lIV = new MobileNetworkLink(1);
        this.lIW = (PhysicalSource)CacheHelper.AV("ImageTransmissionSource");
        this.lJb = CacheHelper.toBool(CacheHelper.AW("IsMobileNetworkUsing"));
    }

    private void initListener() {
    }

    public boolean isSupported() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataModule4GGetPushOperator dataModule4GGetPushOperator0) {
        if(!dataModule4GGetPushOperator0.isGetted()) {
            return;
        }
        if(dataModule4GGetPushOperator0.getCardType() != DataModule4GCardType.UNKNOWN && dataModule4GGetPushOperator0.getCardType() != DataModule4GCardType.NODATA) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataModule4GGetPushOperator0);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataModule4GGetPushSignal dataModule4GGetPushSignal0) {
        if(!dataModule4GGetPushSignal0.isGetted()) {
            return;
        }
        if(dataModule4GGetPushSignal0.getCardType() != DataModule4GCardType.UNKNOWN && dataModule4GGetPushSignal0.getCardType() != DataModule4GCardType.NODATA) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataModule4GGetPushSignal0);
        }
    }

    private void vH(boolean z) {
    }

    private void vI(boolean z) {
    }

    class dji.sdk.mobilenetwork.MobileNetworkManager.1 implements DJIParamAccessListener {
        final MobileNetworkManager lJe;

        dji.sdk.mobilenetwork.MobileNetworkManager.1(MobileNetworkManager mobileNetworkManager0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }


    class dji.sdk.mobilenetwork.MobileNetworkManager.2 implements DJIParamAccessListener {
        final MobileNetworkManager lJe;

        dji.sdk.mobilenetwork.MobileNetworkManager.2(MobileNetworkManager mobileNetworkManager0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            if(!CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) {
                return;
            }
            if(("IsMobileNetworkUsing".equals(dJISDKCacheKey0.dXy())) || ("Mode".equals(dJISDKCacheKey0.dXy())) || ("ModelName".equals(dJISDKCacheKey0.dXy()))) {
                boolean z = CacheHelper.toBool(CacheHelper.AW("IsMobileNetworkUsing"));
                this.lJe.lJb = z;
                RCMode rCMode0 = (RCMode)CacheHelper.AT("Mode");
                boolean z1 = ServiceManager.getInstance().isRemoteOK();
                int v = 1;
                Model model0 = (Model)CacheHelper.AB("ModelName");
                DJILog.logWriteD("MobileNetworkManager", "change lte video. using lte " + this.lJe.lJb + " rc : " + rCMode0 + " product " + model0, "MobileNetworkManager");
                if(!z1 || !this.lJe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rCMode0)) {
                    v = 0;
                }
                if(v != 0) {
                    if(CommonUtil.isPM420Platform()) {
                        this.lJe.vH(this.lJe.lJb);
                        return;
                    }
                    if(CommonUtil.isPM430Platform()) {
                        this.lJe.vI(this.lJe.lJb);
                    }
                }
            }
        }
    }


    class dji.sdk.mobilenetwork.MobileNetworkManager.6 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$DeviceType;

        static {
        }
    }

}

