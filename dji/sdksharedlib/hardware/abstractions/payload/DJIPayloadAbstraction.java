package dji.sdksharedlib.hardware.abstractions.payload;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.common.airlink.VideoFeedPriority;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.payload.PayloadWidget.PayloadWidgetType;
import dji.common.payload.PayloadWidget;
import dji.common.util.CallbackUtils;
import dji.internal.liveview.PM430VideoStreamManager;
import dji.internal.logics.CommonUtil;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC.Type;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataGetPushDataFromPayload;
import dji.midware.data.model.P3.DataGetPushFloatHintMsgFromPayload;
import dji.midware.data.model.P3.DataGetPushPayloadStatus;
import dji.midware.data.model.P3.DataGetPushPayloadWidgetProperty;
import dji.midware.data.model.P3.DataGetPushPayloadWidgetStatus;
import dji.midware.data.model.P3.DataPayloadGetTextParam;
import dji.midware.data.model.P3.DataPayloadSetWidget;
import dji.midware.data.model.P3.DataSkyportGetActivateStatus;
import dji.midware.data.model.common.DataPushPayLoadStatusUtils.Sender;
import dji.midware.data.model.common.DataPushPayLoadStatusUtils;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIPayloadAbstraction extends DJISDKCacheHWAbstraction {
    public class SkyPortHandler extends Handler {
        final DJIPayloadAbstraction mbK;

        public SkyPortHandler(DJIPayloadAbstraction dJIPayloadAbstraction0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    protected HandlerThread handlerThread;
    protected PM430VideoStreamManager jrr;
    private int mbA;
    protected int mbB;
    protected int mbC;
    protected int mbD;
    protected int mbE;
    protected int mbF;
    protected SkyPortHandler mbG;
    protected AtomicBoolean mbH;
    protected AtomicInteger mbI;
    protected AtomicBoolean mbJ;
    private static final float mbp;
    private static final float mbq;
    private List mbr;
    protected Object mbs;
    protected AtomicBoolean mbt;
    private float mbu;
    private long mbv;
    private long mbw;
    private static final int mbx;
    private static final int mby;
    private long mbz;

    protected void Il(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.8 implements InnerCallback {
            final DJIPayloadAbstraction mbK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIPayloadAbstraction.this = dJIPayloadAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.4 implements DJIDataCallBack {
            final DJIPayloadAbstraction mbK;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.4(DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIPayloadAbstraction.this = dJIPayloadAbstraction0;
                this.val$dcgv = dataCommonGetVersion0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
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

    @Setter("ChannelPriority")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeedPriority videoFeedPriority0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dPQ(), null)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_DISCONNECTED);
            return;
        }
        if(!CommonUtil.isPM430Platform()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        if(videoFeedPriority0 == VideoFeedPriority.UNKNOWN) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        if(!this.mbH.get()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_SYSTEM_BUSY);
        }
        this.Illllll(Math.round(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoFeedPriority0)) * 2, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, byte[] arr_b) {
    }

    private float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeedPriority videoFeedPriority0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGetPushPayloadWidgetStatus dataGetPushPayloadWidgetStatus0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.6 implements DJIDataCallBack {
            final DJIPayloadAbstraction mbK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.6(DJIPayloadAbstraction dJIPayloadAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0, PayloadWidgetType payloadWidget$PayloadWidgetType0) {
    }

    @Action("setValueForWidget")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0, PayloadWidgetType payloadWidget$PayloadWidgetType0, Integer integer1) {
        if(!this.mbt.get()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_SYSTEM_BUSY);
            return;
        }
        if(this.mbr != null && !this.dl(integer0.intValue(), payloadWidget$PayloadWidgetType0.value())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        Sender dataPushPayLoadStatusUtils$Sender0 = this.dPQ();
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataPushPayLoadStatusUtils$Sender0, dJISDKCacheHWAbstraction$InnerCallback0)) {
            return;
        }
        ((DataPayloadSetWidget)new DataPayloadSetWidget().OQ(integer0.intValue()).OP(payloadWidget$PayloadWidgetType0.value()).OR(integer1.intValue()).OS(dataPushPayLoadStatusUtils$Sender0.kHF).setReceiverId(dataPushPayLoadStatusUtils$Sender0.kHG, DataPayloadSetWidget.class)).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {

        class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.1 implements DJIParamAccessListener {
            final DJIPayloadAbstraction mbK;

            dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.1(DJIPayloadAbstraction dJIPayloadAbstraction0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Sender dataPushPayLoadStatusUtils$Sender0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dataPushPayLoadStatusUtils$Sender0 == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_DISCONNECTED);
            return false;
        }
        return true;
    }

    protected void aSU() {
    }

    protected Sender dPQ() {
    }

    protected void dVv() {
    }

    protected boolean dVw() {

        class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.2 implements InnerCallback {
            final DJIPayloadAbstraction mbK;

            dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.2() {
                DJIPayloadAbstraction.this = dJIPayloadAbstraction0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
                DJIPayloadAbstraction.this.mbI.decrementAndGet();
                DJIPayloadAbstraction.this.mbG.postDelayed(new Runnable() {
                    final dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.2 mbL;

                    @Override
                    public void run() {
                        DJIPayloadAbstraction.this.dVw();
                    }
                }, 1000L);
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.2.1 implements Runnable {
                    final dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.2 mbL;

                    dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.2.1(dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.2 dJIPayloadAbstraction$20) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    private void dVx() {
    }

    @Getter("uploadLimit")
    public void da(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(Float.valueOf(this.mbu));
        }
    }

    public void db(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.3 implements DJIDataCallBack {
            final DJIPayloadAbstraction mbK;
            final DataPayloadGetTextParam mbM;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.3(DataPayloadGetTextParam dataPayloadGetTextParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIPayloadAbstraction.this = dJIPayloadAbstraction0;
                this.mbM = dataPayloadGetTextParam0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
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

    public void dc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("SerialNumber")
    public void dd(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Sender dataPushPayLoadStatusUtils$Sender0 = this.dPQ();
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataPushPayLoadStatusUtils$Sender0, dJISDKCacheHWAbstraction$InnerCallback0)) {
            return;
        }
        DataCommonGetSNOfMavicRC dataCommonGetSNOfMavicRC0 = new DataCommonGetSNOfMavicRC();
        dataCommonGetSNOfMavicRC0.setDeviceType(DeviceType.find(dataPushPayLoadStatusUtils$Sender0.kHF));
        dataCommonGetSNOfMavicRC0.setReceiverId(dataPushPayLoadStatusUtils$Sender0.kHG);
        dataCommonGetSNOfMavicRC0.setCommandType(Type.BOARD_NUMBER);
        dataCommonGetSNOfMavicRC0.start(new DJIDataCallBack(dataCommonGetSNOfMavicRC0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIPayloadAbstraction mbK;
            final DataCommonGetSNOfMavicRC mbN;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void de(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.7 implements DJIDataCallBack {
            final DJIPayloadAbstraction mbK;
            final DataSkyportGetActivateStatus mbO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.7(DJIPayloadAbstraction dJIPayloadAbstraction0, DataSkyportGetActivateStatus dataSkyportGetActivateStatus0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public boolean dl(int v, int v1) {
        boolean z = false;
        if(this.mbr != null && this.mbr.size() > 0) {
            Object object0 = this.mbs;
            synchronized(object0) {
                for(Object object1: this.mbr) {
                    PayloadWidget payloadWidget0 = (PayloadWidget)object1;
                    if(payloadWidget0.getWidgetType().value() != v1 || payloadWidget0.getWidgetIndex() != v) {
                        continue;
                    }
                    return true;
                }
                return z;
            }
        }
        return false;
    }

    public void onEvent3BackgroundThread(DataGetPushDataFromPayload dataGetPushDataFromPayload0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGetPushFloatHintMsgFromPayload dataGetPushFloatHintMsgFromPayload0) {
        if((dataGetPushFloatHintMsgFromPayload0.isGetted()) && (DataPushPayLoadStatusUtils.isValidSender(this.dPQ(), dataGetPushFloatHintMsgFromPayload0.getSenderType(), dataGetPushFloatHintMsgFromPayload0.getSenderId()))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(dataGetPushFloatHintMsgFromPayload0.getData(), "getFloatWindowDataFromPayload");
        }
    }

    public void onEvent3BackgroundThread(DataGetPushPayloadStatus dataGetPushPayloadStatus0) {
    }

    public void onEvent3BackgroundThread(DataGetPushPayloadWidgetProperty dataGetPushPayloadWidgetProperty0) {
    }

    public void onEvent3BackgroundThread(DataGetPushPayloadWidgetStatus dataGetPushPayloadWidgetStatus0) {
    }

    class dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction.9 {
        static final int[] lPi;

        static {
        }
    }

}

