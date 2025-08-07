package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.injection.components.DaggerViewComponent;
import dji.common.basestation.BaseStationBatteryState;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class HmsRtkModuleStatusView extends AbstractHmsSignalModuleStatusView {
    @interface RtkType {
    }

    FlightControllerRepository dcs;
    AircraftRepository dev;
    private static final int dfO;
    private static final int dfP;
    private static final int dfQ;
    private static final int dfR;
    private int dfS;
    private int dfT;
    private int dfU;
    RtkRepository dfV;
    private CompositeDisposable dfW;

    public HmsRtkModuleStatusView(Context context0) {
    }

    public HmsRtkModuleStatusView(Context context0, AttributeSet attributeSet0) {
    }

    public HmsRtkModuleStatusView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dfS = 0;
        this.dfT = 0;
        this.dfU = -1;
        DaggerViewComponent.aVD().Kkk(((PilotApplication)context0.getApplicationContext()).getAppComponent()).aVE().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void Illllllllllllllll(Integer integer0) throws Exception {
    }

    private void Illlllllllllllllll(Integer integer0) throws Exception {
    }

    private void Kkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) throws Exception {
        return !boolean0.booleanValue() || !boolean1.booleanValue() ? Boolean.valueOf(false) : Boolean.valueOf(true);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseStationBatteryState baseStationBatteryState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected Observable alS() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alT() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alV() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsSignalModuleStatusView
    protected void ame() {
    }

    protected TextView amf() {
    }

    private void aml() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsSignalModuleStatusView
    protected int getCurrentSignalLevel() {
    }

    private void lH(int v) {
    }

    private int lI(int v) {
        if(!this.isConnected()) {
            return 0x7F110E3B;  // string:hms_module_rtk "RTK"
        }
        switch(v) {
            case 1: {
                return 0x7F110E3D;  // string:hms_module_rtk_type_drtk2 "D-RTK 2"
            }
            case 2: {
                return 0x7F110E3E;  // string:hms_module_rtk_type_network_rtk "Qianxun RTK"
            }
            case 3: {
                return 0x7F110E3C;  // string:hms_module_rtk_type_custom_network_rtk "Custom RTK"
            }
            default: {
                return 0x7F110E3B;  // string:hms_module_rtk "RTK"
            }
        }
    }

    public static void lambda$CgDek_J7GWjpIsscZ38nlzgoC8E(HmsRtkModuleStatusView hmsRtkModuleStatusView0, ReferenceStationSource referenceStationSource0, Boolean boolean0) {
    }

    public static void lambda$WSy3ktsDzfbw3At191VoztOibyo(HmsRtkModuleStatusView hmsRtkModuleStatusView0, Integer integer0) {
        hmsRtkModuleStatusView0.Illlllllllllllllll(integer0);
    }

    public static void lambda$cOrsVqJIecznc7hGRQ5Esib-EC0(HmsRtkModuleStatusView hmsRtkModuleStatusView0, Integer integer0) {
        hmsRtkModuleStatusView0.Illllllllllllllll(integer0);
    }

    public static void lambda$dyCKul1uvA8eBgzulwHU8Fs7Ziw(HmsRtkModuleStatusView hmsRtkModuleStatusView0, Boolean boolean0) {
    }

    public static void lambda$w-ekkMxHEg011RgZWmzKQCBiOO4(HmsRtkModuleStatusView hmsRtkModuleStatusView0, BaseStationBatteryState baseStationBatteryState0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void onConnected() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void onDetachedFromWindow() {
        this.aml();
        super.onDetachedFromWindow();
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void onDisconnect() {
    }

    class com.dji.industry.pilot.diagnostic.hms.widget.HmsRtkModuleStatusView.1 {
        static final int[] dfX;

        static {
        }
    }

}

