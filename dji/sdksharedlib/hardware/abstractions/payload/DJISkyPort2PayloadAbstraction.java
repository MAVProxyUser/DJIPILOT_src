package dji.sdksharedlib.hardware.abstractions.payload;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.common.error.DJIError;
import dji.common.error.DJIPayloadError;
import dji.common.payload.PayloadFileInfo.FileType;
import dji.common.payload.PayloadFileInfo;
import dji.common.payload.PayloadTextParam.Builder;
import dji.common.payload.PayloadWidget;
import dji.common.payload.PayloadWidgetJson.ConfigInterface;
import dji.common.payload.PayloadWidgetJson.MainInterface;
import dji.common.payload.PayloadWidgetJson.Version;
import dji.common.payload.PayloadWidgetJson;
import dji.common.util.CallbackUtils;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.DJIPSDKFileManager;
import dji.logic.album.manager.litchis.DJIFileListLoader;
import dji.logic.album.manager.litchis.DJIPSDKFileLoader;
import dji.logic.album.model.DJIAlbumDirInfo;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.data.model.P3.DataGetPushPayloadWidgetStatus;
import dji.midware.data.model.P3.DataPayloadAppSystemInfoNotify.AppLanguage;
import dji.midware.data.model.P3.DataPayloadAppSystemInfoNotify.ScreenType;
import dji.midware.data.model.P3.DataPayloadAppSystemInfoNotify;
import dji.midware.data.model.P3.DataPushPSDKStreamInfo;
import dji.midware.data.model.P3.DataSkyport2GetActivateStatus;
import dji.midware.data.model.common.DataPushPayLoadStatusUtils.Sender;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DJISkyPort2PayloadAbstraction extends DJIPayloadAbstraction {
    public class SkyPort2Handler extends SkyPortHandler {
        final DJISkyPort2PayloadAbstraction mca;

        public SkyPort2Handler(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0, Looper looper0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction$SkyPortHandler
        public void handleMessage(Message message0) {
        }
    }

    private DJIPSDKFileLoader jPt;
    private DJIFileListLoader jPu;
    public static final String mbP;
    public static final int mbQ;
    public static final int mbR;
    public static final int mbS;
    public static final int mbT;
    private DJIAlbumFileInfo mbU;
    private List mbV;
    private List mbW;
    protected boolean mbX;
    private DJIAlbumPullListener mbY;
    private DJIAlbumPullListener mbZ;

    private Message Wwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0, Object object0, String s) {
        dJISkyPort2PayloadAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(object0, s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0, Object object0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGetPushPayloadWidgetStatus dataGetPushPayloadWidgetStatus0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0, Object object0, String s) {
    }

    static Message Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0, int v, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetJson payloadWidgetJson0) {
        Version payloadWidgetJson$Version0 = payloadWidgetJson0.version;
        if(payloadWidgetJson$Version0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidgetJson$Version0, "PayloadWidgetListVersion");
        }
        MainInterface payloadWidgetJson$MainInterface0 = payloadWidgetJson0.main_interface;
        if(payloadWidgetJson$MainInterface0 != null) {
            this.mbV = PayloadWidgetJson.generateWidget(payloadWidgetJson$MainInterface0.widget_list);
            if(payloadWidgetJson$MainInterface0.floating_window != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidgetJson$MainInterface0.floating_window, "PayloadWidgetFloatingWindow");
            }
        }
        ConfigInterface payloadWidgetJson$ConfigInterface0 = payloadWidgetJson0.config_interface;
        if(payloadWidgetJson$ConfigInterface0 != null) {
            this.mbW = PayloadWidgetJson.generateWidget(payloadWidgetJson$ConfigInterface0.widget_list);
            if(payloadWidgetJson$ConfigInterface0.text_input_box != null) {
                Builder payloadTextParam$Builder0 = Builder.aPayloadTextParam();
                payloadTextParam$Builder0.visible(payloadWidgetJson$ConfigInterface0.text_input_box.is_enable);
                payloadTextParam$Builder0.title(payloadWidgetJson$ConfigInterface0.text_input_box.widget_name);
                payloadTextParam$Builder0.desc(payloadWidgetJson$ConfigInterface0.text_input_box.placeholder_text);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(payloadTextParam$Builder0.build(), "getInputTextParam");
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGetPushPayloadWidgetStatus.getInstance());
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0, Object object0, String s) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction
    protected void aSU() {
        this.handlerThread = new HandlerThread("DJIPayloadAbstraction_" + this.index);
        this.handlerThread.start();
        this.mbG = new SkyPort2Handler(this, this.handlerThread.getLooper());
    }

    private void dVA() {
    }

    private void dVB() {
    }

    private void dVC() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction
    protected void dVv() {
    }

    private void dVy() {
        Sender dataPushPayLoadStatusUtils$Sender0 = this.dPQ();
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataPushPayLoadStatusUtils$Sender0, null)) {
            this.jPu.dhQ();
            this.jPu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mbY);
            DeviceType deviceType0 = DeviceType.find(dataPushPayLoadStatusUtils$Sender0.kHF);
            this.jPu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(deviceType0);
            this.jPu.HL(dataPushPayLoadStatusUtils$Sender0.kHG);
            this.jPu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Storage.SDCARD);
            this.jPu.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType.PSDK_WIDGET);
            this.jPu.HF(-1);
            this.jPu.start();
            DJIPSDKFileManager.getInstance().qm(true);
        }
    }

    private boolean dVz() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction
    @Getter("GetActivateInfo")
    public void de(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Sender dataPushPayLoadStatusUtils$Sender0 = this.dPQ();
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataPushPayLoadStatusUtils$Sender0, null)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_DISCONNECTED);
            return;
        }
        DataSkyport2GetActivateStatus dataSkyport2GetActivateStatus0 = new DataSkyport2GetActivateStatus();
        dataSkyport2GetActivateStatus0.setReceiverId(dataPushPayLoadStatusUtils$Sender0.kHG);
        dataSkyport2GetActivateStatus0.start(new DJIDataCallBack(dataSkyport2GetActivateStatus0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJISkyPort2PayloadAbstraction mca;
            final DataSkyport2GetActivateStatus mcb;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction
    public void destroy() {
        super.destroy();
        DJIPSDKFileManager.getInstance().qm(false);
        this.handlerThread.quit();
    }

    public void df(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction.3 implements InnerCallback {
            final DJISkyPort2PayloadAbstraction mca;

            dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction.3(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void dg(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Sender dataPushPayLoadStatusUtils$Sender0 = this.dPQ();
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataPushPayLoadStatusUtils$Sender0, dJISDKCacheHWAbstraction$InnerCallback0)) {
            return;
        }
        AppLanguage dataPayloadAppSystemInfoNotify$AppLanguage0 = AppLanguage.fromValue(Locale.getDefault().getLanguage());
        if(dataPayloadAppSystemInfoNotify$AppLanguage0 == AppLanguage.UNKNOWN) {
            dataPayloadAppSystemInfoNotify$AppLanguage0 = AppLanguage.ENGLISH;
        }
        ((DataPayloadAppSystemInfoNotify)new DataPayloadAppSystemInfoNotify().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataPayloadAppSystemInfoNotify$AppLanguage0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenType.BIG).OK(dataPushPayLoadStatusUtils$Sender0.kHF).setReceiverId(dataPushPayLoadStatusUtils$Sender0.kHG, DataPayloadAppSystemInfoNotify.class)).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction
    public boolean dl(int v, int v1) {
    }

    private PayloadWidget[] go(List list0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction
    public void onEvent3BackgroundThread(DataGetPushPayloadWidgetStatus dataGetPushPayloadWidgetStatus0) {
    }

    public void onEvent3BackgroundThread(DataPushPSDKStreamInfo dataPushPSDKStreamInfo0) {
    }

    class dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction.5 {
        static final int[] mcd;

        static {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction.1 implements DJIAlbumPullListener {
        final DJISkyPort2PayloadAbstraction mca;

        dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction.1() {
            DJISkyPort2PayloadAbstraction.this = dJISkyPort2PayloadAbstraction0;
            super();
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumDirInfo dJIAlbumDirInfo0) {
            if(dJIAlbumDirInfo0 != null && dJIAlbumDirInfo0.jRG != null) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: dJIAlbumDirInfo0.jRG) {
                    DJIAlbumFileInfo dJIAlbumFileInfo0 = (DJIAlbumFileInfo)object0;
                    if("widget_config.json".equals(dJIAlbumFileInfo0.customFileName)) {
                        DJISkyPort2PayloadAbstraction.this.mbU = dJIAlbumFileInfo0;
                        continue;
                    }
                    arrayList0.add(new PayloadFileInfo(dJIAlbumFileInfo0.index, dJIAlbumFileInfo0.customFileName, FileType.find(dJIAlbumFileInfo0.fileType.value()), dJIAlbumFileInfo0.md5));
                }
                SkyPortHandler dJIPayloadAbstraction$SkyPortHandler0 = DJISkyPort2PayloadAbstraction.this.mbG;
                Object[] arr_object = arrayList0.toArray(new PayloadFileInfo[0]);
                dJIPayloadAbstraction$SkyPortHandler0.sendMessage(DJISkyPort2PayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction.this, 1, arr_object));
                return;
            }
            DJISkyPort2PayloadAbstraction.this.mbG.sendMessage(DJISkyPort2PayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISkyPort2PayloadAbstraction.this, 2, DJIPayloadError.INVALID_FORMAT_OF_WIDGET_CONFIGURATION));
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void onStart() {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void onSuccess(Object object0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIAlbumDirInfo)object0));
        }
    }


    class dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction.2 implements DJIAlbumPullListener {
        final DJISkyPort2PayloadAbstraction mca;

        dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction.2(DJISkyPort2PayloadAbstraction dJISkyPort2PayloadAbstraction0) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            if(v > 0L && v1 >= 0L) {
                int v2 = (int)(((float)v1) / ((float)v) * 100.0f);
                if(v2 > 100) {
                    v2 = 100;
                }
                this.mca.mbG.sendMessage(DJISkyPort2PayloadAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mca, 4, Integer.valueOf(v2)));
            }
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void onStart() {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void onSuccess(Object object0) {
        }
    }

}

