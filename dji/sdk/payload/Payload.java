package dji.sdk.payload;

import dji.common.airlink.PhysicalSource;
import dji.common.airlink.VideoFeedPriority;
import dji.common.error.DJIError;
import dji.common.payload.PayloadDeviceType;
import dji.common.payload.PayloadFileInfo;
import dji.common.payload.PayloadProductPhase;
import dji.common.payload.PayloadTextParam;
import dji.common.payload.PayloadWidget.PayloadWidgetType;
import dji.common.payload.PayloadWidget;
import dji.common.payload.PayloadWidgetDownloadListener;
import dji.common.payload.PayloadWidgetJson.FloatingWindow;
import dji.common.payload.PayloadWidgetJson.Version;
import dji.common.payload.PayloadWidgetListener;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.logics.CommonUtil;
import dji.internal.util.Util;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import dji.midware.data.manager.P3.DJIPayloadUsbDataManager.PayloadUsbDataListener;
import dji.midware.data.manager.P3.PM430PayloadDataManager.DataListener;
import dji.midware.data.manager.P3.PM430PayloadDataManager;
import dji.midware.data.model.P3.DataGetPushPayloadWidgetStatus;
import dji.midware.util.DJIEventBusUtil;
import dji.mop.common.Pipelines;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class Payload extends BaseComponent {
    public interface CommandDataCallback {
        void Xxxxxxxxxxx(byte[] arg1);
    }

    public interface HintMessageCallback {
        void Aw(String arg1);
    }

    public interface StreamDataCallback {
        void Kkkk(byte[] arg1, int arg2);
    }

    public interface VideoDataReceivedCallback {
        void Kkk(byte[] arg1, int arg2);
    }

    public interface WidgetValueChangedCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetType arg1, int arg2, int arg3);
    }

    private static final String TAG;
    private DJIKey lJC;
    private DJIKey lJD;
    private HintMessageCallback lJE;
    private CommandDataCallback lJF;
    private VideoDataReceivedCallback lJG;
    private StreamDataCallback lJH;
    private PayloadWidgetListener lJI;
    private KeyListener lJJ;
    private KeyListener lJK;
    protected DJIParamAccessListener lJL;
    private ConcurrentHashMap lJM;
    private Pipelines pipelines;
    private ConcurrentHashMap widgetValues;

    public Payload() {
        this.lJJ = new KeyListener() {
            final Payload lJN;

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
                if(Payload.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lJN) != null) {
                    Payload.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lJN).Aw(object1.toString());
                }
            }
        };
        this.lJK = new KeyListener() {
            final Payload lJN;

            {
                Payload.this = payload0;
                super();
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        };
        this.lJL = new DJIParamAccessListener() {
            final Payload lJN;

            {
                Payload.this = payload0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
        this.lJM = new ConcurrentHashMap(10);
        this.widgetValues = new ConcurrentHashMap(10);
        DJIEventBusUtil.register(this);
    }

    public void Wwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "GetActivateInfo", Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    public void Wwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static StreamDataCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Payload payload0) {
        return payload0.lJH;
    }

    static VideoDataReceivedCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Payload payload0) {
    }

    static PayloadWidgetListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Payload payload0) {
    }

    static CommandDataCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Payload payload0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PayloadWidgetType payloadWidget$PayloadWidgetType0, WidgetValueChangedCallback payload$WidgetValueChangedCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetListener payloadWidgetListener0) {
    }

    static HintMessageCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Payload payload0) {
    }

    public PayloadWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PayloadWidgetType payloadWidget$PayloadWidgetType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PayloadWidgetType payloadWidget$PayloadWidgetType0, int v1, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.performAction(KeyHelper.getPayloadKey(this.index, "setValueForWidget"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[]{v, payloadWidget$PayloadWidgetType0, v1});
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PayloadWidgetType payloadWidget$PayloadWidgetType0, WidgetValueChangedCallback payload$WidgetValueChangedCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "ChannelPriority", new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final Payload lJN;
            final CompletionCallbackWith val$callback;

            {
                Payload.this = payload0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeedPriority videoFeedPriority0, PhysicalSource physicalSource0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.payload.Payload.5 implements DJISetCallback {
            final Payload lJN;
            final CompletionCallback val$callback;

            dji.sdk.payload.Payload.5(Payload payload0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadFileInfo payloadFileInfo0, PayloadWidgetDownloadListener payloadWidgetDownloadListener0) {
        if(payloadWidgetDownloadListener0 != null) {
            payloadWidgetDownloadListener0.onFailure(DJIError.COMMON_UNSUPPORTED);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetDownloadListener payloadWidgetDownloadListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetListener payloadWidgetListener0) {
        this.lJI = payloadWidgetListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommandDataCallback payload$CommandDataCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HintMessageCallback payload$HintMessageCallback0) {
        this.lJE = payload$HintMessageCallback0;
        if(this.lJE != null) {
            KeyManager.getInstance().addListener(this.lJC, this.lJJ);
            return;
        }
        KeyManager.getInstance().removeListener(this.lJJ);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamDataCallback payload$StreamDataCallback0) {

        class dji.sdk.payload.Payload.7 implements DataListener {
            final Payload lJN;

            dji.sdk.payload.Payload.7(Payload payload0) {
            }

            @Override  // dji.midware.data.manager.P3.PM430PayloadDataManager$DataListener
            public void onDataInput(byte[] arr_b, int v) {
            }
        }


        class dji.sdk.payload.Payload.8 implements PayloadUsbDataListener {
            final Payload lJN;

            dji.sdk.payload.Payload.8(Payload payload0) {
            }

            @Override  // dji.midware.data.manager.P3.DJIPayloadUsbDataManager$PayloadUsbDataListener
            public void isBlocking() {
            }

            @Override  // dji.midware.data.manager.P3.DJIPayloadUsbDataManager$PayloadUsbDataListener
            public void onDataInput(byte[] arr_b, int v) {
                Payload.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lJN).Kkkk(arr_b, v);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoDataReceivedCallback payload$VideoDataReceivedCallback0) {
        if(!CommonUtil.isPM430Platform()) {
            return;
        }
        this.lJG = payload$VideoDataReceivedCallback0;
        if(this.lJG != null) {
            PM430PayloadDataManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, new DataListener() {
                final Payload lJN;

                @Override  // dji.midware.data.manager.P3.PM430PayloadDataManager$DataListener
                public void onDataInput(byte[] arr_b, int v) {
                }
            });
            return;
        }
        PM430PayloadDataManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, null);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WidgetValueChangedCallback payload$WidgetValueChangedCallback0) {
        if(payload$WidgetValueChangedCallback0 != null && (this.lJM != null && !this.lJM.values().isEmpty())) {
            for(Object object0: this.lJM.values()) {
                List list0 = (List)object0;
                if(!list0.contains(payload$WidgetValueChangedCallback0)) {
                    continue;
                }
                synchronized(this) {
                    list0.remove(payload$WidgetValueChangedCallback0);
                    return;
                }
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public String dPF() {
    }

    public PayloadWidget[] dPG() {
    }

    public PayloadProductPhase dPH() {
    }

    public PayloadDeviceType dPI() {
    }

    public boolean dPJ() {
    }

    public PayloadWidget[] dPK() {
    }

    public PayloadWidget[] dPL() {
    }

    public Version dPM() {
    }

    public FloatingWindow dPN() {
    }

    public PayloadTextParam dPO() {
    }

    public PayloadFileInfo[] dPP() {
        return (PayloadFileInfo[])CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getPayloadKey(this.index, "PayloadWidgetsListInfo"));
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public Pipelines getPipelines() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void init(int v) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent3BackgroundThread(DataGetPushPayloadWidgetStatus dataGetPushPayloadWidgetStatus0) {
        if(!this.lJM.keySet().isEmpty()) {
            for(Object object0: this.lJM.keySet()) {
                String s = (String)object0;
                if(((Integer)dataGetPushPayloadWidgetStatus0.getAllWidgetValue().get(s)).equals(this.widgetValues.get(s))) {
                    continue;
                }
                synchronized(this) {
                    for(Object object1: ((List)this.lJM.get(s))) {
                        ((WidgetValueChangedCallback)object1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetType.find(Integer.valueOf(s.substring(0, s.indexOf(":"))).intValue()), Integer.valueOf(s.substring(s.indexOf(":") + 1, s.length())).intValue(), ((Integer)dataGetPushPayloadWidgetStatus0.getAllWidgetValue().get(s)).intValue());
                    }
                }
            }
        }
        for(Object object2: dataGetPushPayloadWidgetStatus0.getAllWidgetValue().keySet()) {
            this.widgetValues.put(((String)object2), dataGetPushPayloadWidgetStatus0.getAllWidgetValue().get(((String)object2)));
        }
    }
}

