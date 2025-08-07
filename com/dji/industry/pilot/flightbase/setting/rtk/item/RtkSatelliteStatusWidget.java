package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.error.DJIRTKNetworkServiceError;
import dji.common.flightcontroller.RTKState;
import dji.common.flightcontroller.rtk.NetworkServiceChannelState;
import dji.common.flightcontroller.rtk.NetworkServiceState.Callback;
import dji.common.flightcontroller.rtk.NetworkServiceState;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.mobilenetwork.MobileNetworkState;
import dji.common.product.Model;
import dji.common.remotecontroller.MultiDeviceAggregationState;
import dji.common.remotecontroller.MultiDeviceState;
import dji.internal.logics.CommonUtil;
import dji.internal.rtk.rtcm.RtcmManager;
import dji.internal.rtk.rtkutil.DGenSettingManager;
import dji.keysdk.BaseStationKey;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.MobileNetworkKey;
import dji.keysdk.ProductKey;
import dji.keysdk.RemoteControllerKey;
import io.reactivex.disposables.CompositeDisposable;

public class RtkSatelliteStatusWidget extends DividerLinearLayout implements View.OnClickListener, KeyView, Callback {
    private static final String TAG;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey dwd;
    private DJIKey dwe;
    private DJIKey dwf;
    private DJIKey dwg;
    private ReferenceStationSource dwj;
    private NetworkServiceChannelState dwk;
    private DJIKey dxT;
    private DJIKey eqV;
    private DJIKey esE;
    private boolean etq;
    private DJIKey etw;
    private DJIKey etx;
    private static final int evL;
    private static final int evM;
    private static final int evN;
    private boolean evO;
    private boolean evP;
    private boolean evQ;
    private String evR;
    private String evS;
    private MobileNetworkState evT;
    private RTKState evU;
    private MobileNetworkState evV;
    private MobileNetworkState evW;
    private DJIRTKNetworkServiceError evX;
    private DJIKey evY;
    private DJIKey evZ;
    private DJIKey ewa;
    RtkStatusItemWidget mBsView;
    private CompositeDisposable mCompositeDisposable;
    RtkStatusItemWidget mGsView;
    private boolean mIsAircraftConnected;
    RtkStatusItemWidget mLabelView;
    TextCell mRtkConnectStatusTextCell;

    static {
    }

    public RtkSatelliteStatusWidget(Context context0) {
    }

    public RtkSatelliteStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkSatelliteStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkSatelliteStatusWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.mIsAircraftConnected = false;
        this.dwk = NetworkServiceChannelState.UNKNOWN;
        this.evX = DJIRTKNetworkServiceError.UNKNOWN;
        this.eqV = FlightControllerKey.createRTKKey("RTKState");
        this.dwd = FlightControllerKey.createRTKKey("RtkConnectType");
        this.evY = MobileNetworkKey.create("RemoteControllerNetworkState");
        this.evZ = MobileNetworkKey.create("AircraftNetworkState");
        this.dxT = ProductKey.create("Connection");
        this.dwe = RemoteControllerKey.create("MultiDeviceAggregationState");
        this.duy = ProductKey.create("ModelName");
        this.dwf = FlightControllerKey.createRTKKey("RtkReferenceStationSource");
        this.ewa = MobileNetworkKey.create("BaseStationNetworkState");
        this.etw = FlightControllerKey.createRTKKey("RTKConnectedWithBaseStation");
        this.dwg = FlightControllerKey.createRTKKey("RTKBaseStationConnectionState");
        this.esE = BaseStationKey.create("Name");
        this.etx = FlightControllerKey.create("AreMotorsOn");
        this.Llllllllllll(context0);
        this.aGF();
    }

    private void Llllllllllll(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKState rTKState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKState rTKState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKState rTKState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0, int v) {
    }

    private void aEA() {
    }

    private void aGF() {
    }

    private void aMu() {
        if(this.asX()) {
            this.aNA();
            return;
        }
        this.aNv();
    }

    private void aNA() {
    }

    private void aNB() {
        if(this.evP) {
            if(this.dqS == Model.MATRICE_300_RTK) {
                this.mRtkConnectStatusTextCell.setContent(this.evS);
                this.mRtkConnectStatusTextCell.setContentColor(AndUtil.jb(0x7F060389));  // color:white
                return;
            }
            this.mRtkConnectStatusTextCell.setContent(this.getString(0x7F11198C));  // string:setting_menu_rtk_state_connect "RTK connected. RTK data in use"
            this.mRtkConnectStatusTextCell.setContentColor(AndUtil.jb(0x7F060315));  // color:setting_menu_rtk_tiny_green
            return;
        }
        if(this.evO) {
            this.mRtkConnectStatusTextCell.setContent(this.getString(0x7F11198D));  // string:setting_menu_rtk_state_connect_not_healthy "RTK connected. RTK data converging"
            this.mRtkConnectStatusTextCell.setContentColor(AndUtil.jb(0x7F0600B1));  // color:diagnostics_warning_title
            return;
        }
        this.mRtkConnectStatusTextCell.setContent(this.getString(0x7F111990));  // string:setting_menu_rtk_state_disconnect "Not Connected"
        this.mRtkConnectStatusTextCell.setContentColor(AndUtil.jb(0x7F060314));  // color:setting_menu_rtk_red
    }

    private void aNC() {
    }

    private boolean aND() {
    }

    private void aNE() {
    }

    private void aNF() {
    }

    private void aNt() {
        this.dqS = (Model)this.drg.getValue(this.duy);
        if(this.drg.getValue(this.dxT) != null) {
            this.mIsAircraftConnected = ((Boolean)this.drg.getValue(this.dxT)).booleanValue();
        }
        if(this.dwj == null || this.dwj == ReferenceStationSource.UNKNOWN) {
            this.dwj = ReferenceStationSource.find(DGenSettingManager.getInstance().dgh());
        }
        if(this.dqS == Model.PHANTOM_4_RTK && this.drg.getValue(this.dwe) != null) {
            MultiDeviceState multiDeviceState0 = ((MultiDeviceAggregationState)this.drg.getValue(this.dwe)).getRtkBaseStationState();
            if(multiDeviceState0 != null) {
                this.evO = multiDeviceState0 == MultiDeviceState.CONNECTED;
            }
        }
    }

    private void aNu() {
    }

    private void aNv() {
    }

    private void aNw() {
    }

    private void aNx() {
    }

    private void aNy() {
    }

    private void aNz() {
        this.evR = "";
        this.mRtkConnectStatusTextCell.setRightImageVisibility(8);
        this.mRtkConnectStatusTextCell.setInfoImageVisibility(8);
        if(this.dwj == ReferenceStationSource.NETWORK_RTK) {
            this.evR = this.getString(0x7F1119AD);  // string:setting_menu_rtk_type_nrtk "Network RTK"
        }
        else if(this.dwj == ReferenceStationSource.BASE_STATION) {
            this.evR = this.getString(0x7F1119B0);  // string:setting_menu_rtk_type_rtk_station "D-RTK2 Mobile Station"
            if(CommonUtil.isPM430Platform()) {
                this.mRtkConnectStatusTextCell.setRightImageVisibility(0);
                this.mRtkConnectStatusTextCell.setInfoImageVisibility(0);
            }
        }
        else if(this.dwj == ReferenceStationSource.DPS) {
            this.evR = this.getString(0x7F1119AC);  // string:setting_menu_rtk_type_dps "DPS"
        }
        else if(this.dwj == ReferenceStationSource.CUSTOM_NETWORK_SERVICE) {
            this.evR = this.getString(0x7F1119AB);  // string:setting_menu_rtk_type_custom_rtk "Custom Network RTK"
        }
        this.mBsView.setName(this.evR);
    }

    private boolean asX() {
    }

    private String azI() {
    }

    private String getString(int v) {
    }

    private String getString(int v, String s) {
    }

    public static void lambda$4UQZnYQpbf-BsDCajR9uvPPGb_4(RtkSatelliteStatusWidget rtkSatelliteStatusWidget0) {
    }

    public static void lambda$7HEJpYg-5Yt4-avamqreAbdgsBo(RtkSatelliteStatusWidget rtkSatelliteStatusWidget0) {
        rtkSatelliteStatusWidget0.aNF();
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
    }

    @Subscribe(tags = {@Tag("tag_rtcm_connection_status")}, thread = EventThread.MAIN_THREAD)
    public void onEventRTCMConnectionChanged(SimpleEvent simpleEvent0) {
        this.onNetworkServiceStateUpdate(RtcmManager.getInstance().dge());
    }

    public void onEventRTCMTypeChanged(SimpleEvent simpleEvent0) {
    }

    @Override  // dji.common.flightcontroller.rtk.NetworkServiceState$Callback
    public void onNetworkServiceStateUpdate(NetworkServiceState networkServiceState0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1 {
        static final int[] cSb;

        static {
            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb = new int[NetworkServiceChannelState.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_CONNECTED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_NORMAL.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_USER_HAS_ACTIVATE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_USER_ACCOUNT_EXPIRES_SOON.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_USE_DEFAULT_MOUNTPOINT.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.TRANSMITTING.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_AUTH_FAILED.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_USER_NOT_BOUND.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_USER_NOT_ACTIVATED.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.SERVICE_SUSPENSION.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.ACCOUNT_EXPIRED.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_ILLEGAL_UTC_TIME.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.NETWORK_NOT_REACHABLE.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_CONNECTING.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.RTCM_SET_COORDINATE_FAILURE.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.LOGIN_FAILURE.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.ACCOUNT_ERROR.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.CONNECTING.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.INVALID_REQUEST.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSatelliteStatusWidget.1.cSb[NetworkServiceChannelState.SERVER_NOT_REACHABLE.ordinal()] = 20;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

