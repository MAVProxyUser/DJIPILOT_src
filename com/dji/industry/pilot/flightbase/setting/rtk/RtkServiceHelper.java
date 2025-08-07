package com.dji.industry.pilot.flightbase.setting.rtk;

import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent.ComponentKey;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.internal.rtk.rtcm.RtcmManager;
import dji.internal.rtk.rtkutil.DGenSettingManager;
import dji.keysdk.DJIKey;
import dji.sdk.network.RTKNetworkServiceProvider;
import io.reactivex.disposables.Disposable;

public class RtkServiceHelper implements KeyView {
    static class Holder {
        private static RtkServiceHelper eqS;

        static {
            Holder.eqS = new RtkServiceHelper(null);
        }

        static RtkServiceHelper aLO() {
        }
    }

    private static final String TAG;
    private DJIKey cBS;
    private Disposable csu;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey ecW;
    private DJIKey eqO;
    private ReferenceStationSource eqP;
    private RCMode eqQ;
    private Disposable eqR;
    private boolean mIsConnected;

    private RtkServiceHelper() {
    }

    RtkServiceHelper(com.dji.industry.pilot.flightbase.setting.rtk.RtkServiceHelper.1 rtkServiceHelper$10) {
    }

    private static void Ccccc(Boolean boolean0) throws Exception {
    }

    private void aLL() {
    }

    private void aLM() {
    }

    private void aLN() {
    }

    public static RtkServiceHelper getInstance() {
    }

    public static void lambda$q2MkP-fdaT49AA0JdbB4q5hEGLk(RtkServiceHelper rtkServiceHelper0) {
    }

    public static void lambda$vRiJtI2uqWqFZRqxg-5KIWiF-K0(Boolean boolean0) {
    }

    @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
        if(droneEvent0 != null && droneEvent0.anQ() == ComponentKey.FlightController) {
            if(this.drg.getValue(this.cBS) != null) {
                this.mIsConnected = ((Boolean)this.drg.getValue(this.cBS)).booleanValue();
            }
            LogUtil.d("RtkServiceHelper", "onEventDroneConnectedChanged mIsAircraftConnected: " + this.mIsConnected + " mCurrentType: " + this.eqP);
            if(this.mIsConnected) {
                if(this.eqP == null || this.eqP == ReferenceStationSource.NONE) {
                    this.eqP = ReferenceStationSource.find(DGenSettingManager.getInstance().dgh());
                }
                this.csu = this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eqO, this.eqP).onErrorReturnItem(Boolean.valueOf(false)).subscribe(-..Lambda.RtkServiceHelper.vRiJtI2uqWqFZRqxg-5KIWiF-K0.INSTANCE);
            }
        }
    }

    @Subscribe(tags = {@Tag("network_event_tag")}, thread = EventThread.MAIN_THREAD)
    public void onEventNetChanged(Integer integer0) {
        if((this.mIsConnected) && this.eqP == ReferenceStationSource.NETWORK_RTK && (NetworkUtil.isNetworkAvailable(Pandora.getContext())) && !RtcmManager.getInstance().isRunning()) {
            RTKNetworkServiceProvider.getInstance().Kkkkkkkkkkkkkkkkkkkkkkkk(null);
        }
    }

    public void onStart() {
    }

    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.eqO)) {
            this.eqP = (ReferenceStationSource)object0;
            this.aLL();
            return;
        }
        if(dJIKey0.equals(this.duy)) {
            this.dqS = (Model)object0;
            this.aLL();
            return;
        }
        if(dJIKey0.equals(this.cBS)) {
            this.mIsConnected = ((Boolean)this.drg.getValue(this.cBS)).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.ecW)) {
            this.eqQ = (RCMode)object0;
            this.aLL();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.RtkServiceHelper.1 {
        static final int[] dfX;

        static {
        }
    }

}

