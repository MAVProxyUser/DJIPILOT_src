package dji.sdksharedlib.hardware.abstractions.mobilenetwork.link;

import dji.common.mobilenetwork.MobileNetworkConnectionState;
import dji.common.remotecontroller.RCMode;
import dji.internal.mobilenetwork.MobileNetworkLinkType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushSdrLteStatus.LinkType;
import dji.midware.data.model.P3.DataOsdGetPushSdrLteStatus.NetLinkState;
import dji.midware.data.model.P3.DataOsdGetPushSdrLteStatus.P2PNetLinkStatus;
import dji.midware.data.model.P3.DataOsdGetPushSdrLteStatus;
import dji.midware.data.model.P3.DataOsdSwitchSdrOrLteLink;
import dji.midware.data.model.P3.DataRcSetMaster.MODE;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIMobileNetworkLinkAbstraction extends DJISubComponentHWAbstraction implements DJIParamAccessListener {
    private static final String TAG;
    private int lIJ;
    private static final int lIP;
    private static final int lIQ;

    public void Wwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.mobilenetwork.link.DJIMobileNetworkLinkAbstraction.2 implements DJIDataCallBack {
            final DJIMobileNetworkLinkAbstraction mbl;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.mobilenetwork.link.DJIMobileNetworkLinkAbstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIMobileNetworkLinkAbstraction.this = dJIMobileNetworkLinkAbstraction0;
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

    private DataOsdSwitchSdrOrLteLink Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0) {
        DataOsdSwitchSdrOrLteLink dataOsdSwitchSdrOrLteLink0 = new DataOsdSwitchSdrOrLteLink();
        if(this.lIJ == 1) {
            dataOsdSwitchSdrOrLteLink0.td(true);
            return dataOsdSwitchSdrOrLteLink0;
        }
        dataOsdSwitchSdrOrLteLink0.td(false);
        dataOsdSwitchSdrOrLteLink0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE.Master);
        return dataOsdSwitchSdrOrLteLink0;
    }

    private MobileNetworkConnectionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetLinkState dataOsdGetPushSdrLteStatus$NetLinkState0) {
    }

    private P2PNetLinkStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOsdGetPushSdrLteStatus dataOsdGetPushSdrLteStatus0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, P2PNetLinkStatus dataOsdGetPushSdrLteStatus$P2PNetLinkStatus0) {
        MobileNetworkLinkType mobileNetworkLinkType0 = MobileNetworkLinkType.LINK_AUTO;
        boolean z = true;
        switch(dji.sdksharedlib.hardware.abstractions.mobilenetwork.link.DJIMobileNetworkLinkAbstraction.3.mbm[dataOsdGetPushSdrLteStatus$P2PNetLinkStatus0.getLinkType().ordinal()]) {
            case 1: {
                mobileNetworkLinkType0 = MobileNetworkLinkType.LINK_LTE;
                break;
            }
            case 2: {
                mobileNetworkLinkType0 = MobileNetworkLinkType.LINK_SDR;
                break;
            }
            case 3: {
                mobileNetworkLinkType0 = MobileNetworkLinkType.LINK_AUTO;
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkLinkType0, KeyHelper.getMobileNetworkLinkKey(v, "SwitchLinkType"));
        if(dataOsdGetPushSdrLteStatus$P2PNetLinkStatus0.getLinkType() != LinkType.LTE) {
            z = false;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), KeyHelper.getMobileNetworkLinkKey(v, "SwitchLteLinkEnabled"));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.mobilenetwork.link.DJIMobileNetworkLinkAbstraction.1 implements DJIDataCallBack {
            final DJIMobileNetworkLinkAbstraction mbl;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.mobilenetwork.link.DJIMobileNetworkLinkAbstraction.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIMobileNetworkLinkAbstraction.this = dJIMobileNetworkLinkAbstraction0;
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

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, s1, v1, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.lIJ = v1;
        DJIEventBusUtil.register(this);
    }

    private void dVr() {
    }

    private void dVs() {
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

    public void onEvent3BackgroundThread(DataOsdGetPushSdrLteStatus dataOsdGetPushSdrLteStatus0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.sdksharedlib.hardware.abstractions.mobilenetwork.link.DJIMobileNetworkLinkAbstraction.3 {
        static final int[] dXY;
        static final int[] mbm;
        static final int[] mbn;

        static {
        }
    }

}

