package dji.sdksharedlib.hardware.abstractions.airlink.lb;

import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeDataRate;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.LightbridgeTransmissionMode;
import dji.internal.airlink.WorkingFrequency;
import dji.log.DJILog;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataDm368SetGParams.CmdId;
import dji.midware.data.model.P3.DataDm368SetGParams;
import dji.midware.data.model.P3.DataOsdGetPushChannalStatus;
import dji.midware.data.model.P3.DataOsdGetPushSignalQuality;
import dji.midware.data.model.P3.DataOsdGetPushSweepFrequency;
import dji.midware.data.model.P3.DataRcGetPushParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public abstract class LightbridgeAbstraction extends DJISubComponentHWAbstraction implements DJIParamAccessListener {
    private static final String TAG;
    protected LightbridgeFrequencyBand lCA;
    protected Integer[] lCB;
    private static final int lOl;
    private static final int lOm;
    private static final int lOn;
    protected final Integer[] lOo;
    protected ChannelSelectionMode lOp;
    protected LightbridgeFrequencyBand[] lOq;

    public abstract void Kkkkkkkkkkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkkkkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkkkkkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkkkkkkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkkkkkkkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkkkkkkkkkk(InnerCallback arg1);

    @Getter("ChannelSelectionMode")
    public abstract void Kkkkkkkkkkkkkkkkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback arg1);

    public abstract void Kkkkkkkkkkkkkkkkkkkkkkkkkk(InnerCallback arg1);

    private int Te(int v) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwww(float arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwww(float arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwww(float arg1, InnerCallback arg2);

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, InnerCallback arg2);

    @Setter("isEXTVideoInputPortEnabled")
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, InnerCallback arg2);

    @Setter("ChannelSelectionMode")
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelSelectionMode arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeDataRate arg1, InnerCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeTransmissionMode arg1, InnerCallback arg2);

    @Setter("WorkingFrequency")
    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WorkingFrequency arg1, InnerCallback arg2);

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId dataDm368SetGParams$CmdId0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataDm368SetGParams dataDm368SetGParams0 = new DataDm368SetGParams();
        dataDm368SetGParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataDm368SetGParams$CmdId0, v);
        dataDm368SetGParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final LightbridgeAbstraction lOr;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, s1, v1, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
        new Builder().Bt("AirLink").TQ(0).Bu("LightbridgeLink").TR(0);
        CacheHelper.Wwwwwwwwwwwwwwwwwwwww(this, new String[]{"ChannelSelectionMode"});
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

    public boolean isDualEncodeModeSupported() {
    }

    public abstract boolean isSecondaryVideoOutputSupported();

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushChannalStatus dataOsdGetPushChannalStatus0) {
        if(dataOsdGetPushChannalStatus0 != null) {
            DJILog.d("LightbridgeLinkKeys.OCU_CHANNEL_STATUS", new Object[0]);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushChannalStatus0.getChannelStatus(), "AirChannelStatus");
        }
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSignalQuality dataOsdGetPushSignalQuality0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSweepFrequency dataOsdGetPushSweepFrequency0) {
    }

    public void onEvent3BackgroundThread(DataRcGetPushParams dataRcGetPushParams0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
            this.lOp = (ChannelSelectionMode)CacheHelper.AE("ChannelSelectionMode");
        }
    }
}

