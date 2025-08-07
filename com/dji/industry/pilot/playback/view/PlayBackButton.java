package com.dji.industry.pilot.playback.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.cardview.widget.CardView;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.flightbase.livevideo.VideoCameraManager;
import com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeVerifyDialog;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.utils.Navigator;
import dji.common.flightcontroller.accesslocker.AccessLockerState;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.common.product.Model;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import io.reactivex.disposables.CompositeDisposable;

public class PlayBackButton extends CardView implements View.OnClickListener, KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class PromptType extends Enum {
        public static final enum PromptType gmJ;
        public static final enum PromptType gmK;
        public static final enum PromptType gmL;
        public static final enum PromptType gmM;
        public static final enum PromptType gmN;
        public static final enum PromptType gmO;
        public static final enum PromptType gmP;
        public static final enum PromptType gmQ;
        public static final enum PromptType gmR;
        private static final PromptType[] gmS;

        static {
        }

        private PromptType(String s, int v) {
        }

        public static PromptType valueOf(String s) {
        }

        public static PromptType[] values() {
        }
    }

    CameraRepository cNe;
    private Model dFC;
    private boolean dLE;
    private DJIKey dSV;
    private DJIKey dTY;
    FirmwareUpgradeRepository dfZ;
    private KeyPresenter dtQ;
    private AccessLockerState eFc;
    private SecurityCodeVerifyDialog eFd;
    private DJIKey eJo;
    MediaRepository eTY;
    private DJIKey faJ;
    private DJIKey gmF;
    private String gmG;
    private CameraIndex[] gmH;
    private CompositeDisposable mCompositeDisposable;

    public PlayBackButton(Context context0) {
    }

    public PlayBackButton(Context context0, AttributeSet attributeSet0) {
    }

    public PlayBackButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void QQO(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PromptType playBackButton$PromptType0) {
    }

    private void aRK() {
    }

    private void asD() {
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.eJo = FlightControllerKey.createAccessLockerKey("AccessLockerState");
        this.dSV = ProductKey.create("Connection");
        this.dTY = ProductKey.create("ModelName");
        this.gmF = FlightControllerKey.create("IsSystemUpgradeAbnormal");
        this.faJ = CameraKey.create("DisplayName");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eJo);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dSV);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTY);
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faJ);
    }

    private void atQ() {
    }

    private boolean bCt() {
    }

    private boolean bCu() {
    }

    private boolean bCv() {
        CameraIndex[] arr_cameraIndex = this.gmH;
        for(int v = 0; v < arr_cameraIndex.length; ++v) {
            if(this.cNe.kD(arr_cameraIndex[v].value())) {
                return true;
            }
        }
        return false;
    }

    private boolean bCw() {
    }

    private void bCx() {
        WaypointMissionState waypointMissionState0 = PilotWaypointMissionOperator.getInstance().getCurrentState();
        if(waypointMissionState0 != WaypointMissionState.EXECUTION_PAUSED && waypointMissionState0 != WaypointMissionState.EXECUTING) {
            if(MultiRcManager.getInstance().aqj()) {
                this.bCy();
                Navigator.ax(this.getContext());
                VideoCameraManager.getInstance().pause();
                return;
            }
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PromptType.gmO);
    }

    private void bCy() {
    }

    private boolean bCz() {
    }

    private void initialize(Context context0) {
    }

    private boolean isLteUsing() {
    }

    public static void lambda$731lFIC-UbJ0Fph0UmvWbrsLvsA(PlayBackButton playBackButton0, Boolean boolean0) {
        playBackButton0.QQO(boolean0);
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

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.playback.view.PlayBackButton.1 {
        static final int[] gmI;

        static {
            com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI = new int[PromptType.values().length];
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmJ.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmK.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmL.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmN.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmO.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmP.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmQ.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.PlayBackButton.1.gmI[PromptType.gmR.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

